package dev.alexshevnin.todoqaplayground.controller;

import dev.alexshevnin.todoqaplayground.dto.TodoItemCreateRequest;
import dev.alexshevnin.todoqaplayground.dto.TodoItemDto;
import dev.alexshevnin.todoqaplayground.mapper.TodoItemMapper;
import dev.alexshevnin.todoqaplayground.model.TodoItem;
import dev.alexshevnin.todoqaplayground.service.TodoItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class TodoItemController {

    private final TodoItemService todoItemService;
    private final TodoItemMapper todoItemMapper;

    @Autowired
    public TodoItemController(TodoItemService todoItemService, TodoItemMapper todoItemMapper) {
        this.todoItemService = todoItemService;
        this.todoItemMapper = todoItemMapper;
    }

    @GetMapping("/items")
    public ResponseEntity<List<TodoItemDto>> getAllTodoItems() {
        List<TodoItem> todoItems = todoItemService.getAllTodoItems();
        List<TodoItemDto> todoItemDtos = todoItems.stream()
                .map(todoItemMapper::toDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(todoItemDtos, HttpStatus.OK);
    }

    @GetMapping("/lists/{listId}/items")
    public ResponseEntity<List<TodoItemDto>> getTodoItemsByListId(@PathVariable Long listId) {
        List<TodoItem> todoItems = todoItemService.getTodoItemsByListId(listId);
        List<TodoItemDto> todoItemDtos = todoItems.stream()
                .map(todoItemMapper::toDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(todoItemDtos, HttpStatus.OK);
    }

    @GetMapping("/items/{id}")
    public ResponseEntity<TodoItemDto> getTodoItemById(@PathVariable Long id) {
        return todoItemService.getTodoItemById(id)
                .map(todoItem -> new ResponseEntity<>(todoItemMapper.toDto(todoItem), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/lists/{listId}/items")
    public ResponseEntity<TodoItemDto> createTodoItem(@PathVariable Long listId, @RequestBody TodoItemCreateRequest request) {
        TodoItem todoItem = new TodoItem();
        todoItem.setTitle(request.getTitle());
        todoItem.setDescription(request.getDescription());
        todoItem.setCompleted(false);
        
        return todoItemService.createTodoItem(listId, todoItem)
                .map(createdTodoItem -> new ResponseEntity<>(todoItemMapper.toDto(createdTodoItem), HttpStatus.CREATED))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/items/{id}")
    public ResponseEntity<TodoItemDto> updateTodoItem(@PathVariable Long id, @RequestBody TodoItemDto todoItemDto) {
        TodoItem todoItem = todoItemMapper.toEntity(todoItemDto);
        return todoItemService.updateTodoItem(id, todoItem)
                .map(updatedTodoItem -> new ResponseEntity<>(todoItemMapper.toDto(updatedTodoItem), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PatchMapping("/items/{id}/complete")
    public ResponseEntity<TodoItemDto> markTodoItemAsCompleted(@PathVariable Long id) {
        return todoItemService.markTodoItemAsCompleted(id)
                .map(completedTodoItem -> new ResponseEntity<>(todoItemMapper.toDto(completedTodoItem), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/items/{id}")
    public ResponseEntity<Void> deleteTodoItem(@PathVariable Long id) {
        boolean deleted = todoItemService.deleteTodoItem(id);
        return deleted ? 
                new ResponseEntity<>(HttpStatus.NO_CONTENT) : 
                new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}