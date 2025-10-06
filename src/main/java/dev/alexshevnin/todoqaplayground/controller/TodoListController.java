package dev.alexshevnin.todoqaplayground.controller;

import dev.alexshevnin.todoqaplayground.dto.TodoListCreateRequest;
import dev.alexshevnin.todoqaplayground.dto.TodoListDto;
import dev.alexshevnin.todoqaplayground.mapper.TodoListMapper;
import dev.alexshevnin.todoqaplayground.model.TodoList;
import dev.alexshevnin.todoqaplayground.service.TodoListService;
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
@RequestMapping("/api/lists")
@Tag(name = "Todo List", description = "Todo List management APIs")
public class TodoListController {

    private final TodoListService todoListService;
    private final TodoListMapper todoListMapper;

    @Autowired
    public TodoListController(TodoListService todoListService, TodoListMapper todoListMapper) {
        this.todoListService = todoListService;
        this.todoListMapper = todoListMapper;
    }

    @Operation(summary = "Get all todo lists", description = "Retrieves a list of all todo lists")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved todo lists", 
                content = @Content(mediaType = "application/json", 
                schema = @Schema(implementation = TodoListDto.class)))
    @GetMapping
    public ResponseEntity<List<TodoListDto>> getAllTodoLists() {
        List<TodoList> todoLists = todoListService.getAllTodoLists();
        List<TodoListDto> todoListDtos = todoLists.stream()
                .map(todoListMapper::toDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(todoListDtos, HttpStatus.OK);
    }

    @Operation(summary = "Get todo list by ID", description = "Retrieves a todo list by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved todo list",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = TodoListDto.class))),
        @ApiResponse(responseCode = "404", description = "Todo list not found",
                    content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<TodoListDto> getTodoListById(
            @Parameter(description = "ID of the todo list to retrieve") @PathVariable Long id) {
        return todoListService.getTodoListById(id)
                .map(todoList -> new ResponseEntity<>(todoListMapper.toDto(todoList), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(summary = "Create a new todo list", description = "Creates a new todo list")
    @ApiResponse(responseCode = "201", description = "Todo list created successfully",
                content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = TodoListDto.class)))
    @PostMapping
    public ResponseEntity<TodoListDto> createTodoList(
            @Parameter(description = "Todo list creation request", required = true)
            @RequestBody TodoListCreateRequest request) {
        TodoList todoList = new TodoList();
        todoList.setName(request.getName());
        TodoList createdTodoList = todoListService.createTodoList(todoList);
        return new ResponseEntity<>(todoListMapper.toDto(createdTodoList), HttpStatus.CREATED);
    }

    @Operation(summary = "Update a todo list", description = "Updates an existing todo list by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Todo list updated successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = TodoListDto.class))),
        @ApiResponse(responseCode = "404", description = "Todo list not found",
                    content = @Content)
    })
    @PutMapping("/{id}")
    public ResponseEntity<TodoListDto> updateTodoList(
            @Parameter(description = "ID of the todo list to update") @PathVariable Long id,
            @Parameter(description = "Updated todo list details", required = true)
            @RequestBody TodoListDto todoListDto) {
        TodoList todoList = todoListMapper.toEntity(todoListDto);
        return todoListService.updateTodoList(id, todoList)
                .map(updatedTodoList -> new ResponseEntity<>(todoListMapper.toDto(updatedTodoList), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Operation(summary = "Delete a todo list", description = "Deletes a todo list by its ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Todo list deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Todo list not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodoList(
            @Parameter(description = "ID of the todo list to delete") @PathVariable Long id) {
        boolean deleted = todoListService.deleteTodoList(id);
        return deleted ? 
                new ResponseEntity<>(HttpStatus.NO_CONTENT) : 
                new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}