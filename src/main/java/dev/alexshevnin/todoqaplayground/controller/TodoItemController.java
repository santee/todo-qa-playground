package dev.alexshevnin.todoqaplayground.controller;

import dev.alexshevnin.todoqaplayground.dto.TodoItemCreateRequest;
import dev.alexshevnin.todoqaplayground.dto.TodoItemDto;
import dev.alexshevnin.todoqaplayground.mapper.TodoItemMapper;
import dev.alexshevnin.todoqaplayground.model.TodoItem;
import dev.alexshevnin.todoqaplayground.service.TodoItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@Tag(name = "Todo Item", description = "Todo Item management APIs")
public class TodoItemController {

    private final TodoItemService todoItemService;
    private final TodoItemMapper todoItemMapper;

    @Autowired
    public TodoItemController(TodoItemService todoItemService, TodoItemMapper todoItemMapper) {
        this.todoItemService = todoItemService;
        this.todoItemMapper = todoItemMapper;
    }

    @Operation(summary = "Get all todo items", description = "Retrieves a list of all todo items")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved todo items", 
                content = @Content(mediaType = "application/json", 
                schema = @Schema(implementation = TodoItemDto.class)))
    @GetMapping("/items")
    public ResponseEntity<List<TodoItemDto>> getAllTodoItems() {
        List<TodoItem> todoItems = todoItemService.getAllTodoItems();
        List<TodoItemDto> todoItemDtos = todoItems.stream()
                .map(todoItemMapper::toDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(todoItemDtos, HttpStatus.OK);
    }

    @Operation(summary = "Get todo items by list ID", description = "Retrieves all todo items belonging to a specific list")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved todo items",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = TodoItemDto.class)))
    })
    @GetMapping("/lists/{listId}/items")
    public ResponseEntity<List<TodoItemDto>> getTodoItemsByListId(
            @Parameter(description = "ID of the todo list to retrieve items from") @PathVariable Long listId) {
        List<TodoItem> todoItems = todoItemService.getTodoItemsByListId(listId);
        List<TodoItemDto> todoItemDtos = todoItems.stream()
                .map(todoItemMapper::toDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(todoItemDtos, HttpStatus.OK);
    }

    @Operation(summary = "Get todo item by ID", description = "Retrieves a todo item by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved todo item",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = TodoItemDto.class))),
        @ApiResponse(responseCode = "404", description = "Todo item not found",
                    content = @Content)
    })
    @GetMapping("/items/{id}")
    public ResponseEntity<TodoItemDto> getTodoItemById(
            @Parameter(description = "ID of the todo item to retrieve") @PathVariable Long id) {
        return todoItemService.getTodoItemById(id)
                .map(todoItem -> new ResponseEntity<>(todoItemMapper.toDto(todoItem), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(summary = "Create a new todo item", description = "Creates a new todo item in a specific list")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Todo item created successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = TodoItemDto.class))),
        @ApiResponse(responseCode = "404", description = "Todo list not found",
                    content = @Content)
    })
    @PostMapping("/lists/{listId}/items")
    public ResponseEntity<TodoItemDto> createTodoItem(
            @Parameter(description = "ID of the todo list to add item to") @PathVariable Long listId,
            @Parameter(description = "Todo item creation request", required = true)
            @RequestBody TodoItemCreateRequest request) {
        TodoItem todoItem = new TodoItem();
        todoItem.setTitle(request.getTitle());
        todoItem.setDescription(request.getDescription());
        todoItem.setCompleted(false);
        
        return todoItemService.createTodoItem(listId, todoItem)
                .map(createdTodoItem -> new ResponseEntity<>(todoItemMapper.toDto(createdTodoItem), HttpStatus.CREATED))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(summary = "Update a todo item", description = "Updates an existing todo item by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Todo item updated successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = TodoItemDto.class))),
        @ApiResponse(responseCode = "404", description = "Todo item not found",
                    content = @Content)
    })
    @PutMapping("/items/{id}")
    public ResponseEntity<TodoItemDto> updateTodoItem(
            @Parameter(description = "ID of the todo item to update") @PathVariable Long id,
            @Parameter(description = "Updated todo item details", required = true)
            @RequestBody TodoItemDto todoItemDto) {
        TodoItem todoItem = todoItemMapper.toEntity(todoItemDto);
        return todoItemService.updateTodoItem(id, todoItem)
                .map(updatedTodoItem -> new ResponseEntity<>(todoItemMapper.toDto(updatedTodoItem), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    
    @Operation(summary = "Toggle todo item completion status", description = "Toggles the completion status of an existing todo item")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Todo item completion status toggled successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = TodoItemDto.class))),
        @ApiResponse(responseCode = "404", description = "Todo item not found",
                    content = @Content)
    })
    @PatchMapping("/items/{id}/toggle")
    public ResponseEntity<TodoItemDto> toggleTodoItemCompletion(
            @Parameter(description = "ID of the todo item to toggle completion status") @PathVariable Long id) {
        return todoItemService.toggleTodoItemCompletion(id)
                .map(todoItem -> new ResponseEntity<>(todoItemMapper.toDto(todoItem), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(summary = "Delete a todo item", description = "Deletes a todo item by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Todo item deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Todo item not found")
    })
    @DeleteMapping("/items/{id}")
    public ResponseEntity<Void> deleteTodoItem(
            @Parameter(description = "ID of the todo item to delete") @PathVariable Long id) {
        boolean deleted = todoItemService.deleteTodoItem(id);
        return deleted ? 
                new ResponseEntity<>(HttpStatus.NO_CONTENT) : 
                new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}