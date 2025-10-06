package dev.alexshevnin.todoqaplayground.controller;

import dev.alexshevnin.todoqaplayground.dto.TodoListCreateRequest;
import dev.alexshevnin.todoqaplayground.dto.TodoListDto;
import dev.alexshevnin.todoqaplayground.mapper.TodoListMapper;
import dev.alexshevnin.todoqaplayground.model.TodoList;
import dev.alexshevnin.todoqaplayground.service.TodoListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/lists")
public class TodoListController {

    private final TodoListService todoListService;
    private final TodoListMapper todoListMapper;

    @Autowired
    public TodoListController(TodoListService todoListService, TodoListMapper todoListMapper) {
        this.todoListService = todoListService;
        this.todoListMapper = todoListMapper;
    }

    @GetMapping
    public ResponseEntity<List<TodoListDto>> getAllTodoLists() {
        List<TodoList> todoLists = todoListService.getAllTodoLists();
        List<TodoListDto> todoListDtos = todoLists.stream()
                .map(todoListMapper::toDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(todoListDtos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TodoListDto> getTodoListById(@PathVariable Long id) {
        return todoListService.getTodoListById(id)
                .map(todoList -> new ResponseEntity<>(todoListMapper.toDto(todoList), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<TodoListDto> createTodoList(@RequestBody TodoListCreateRequest request) {
        TodoList todoList = new TodoList();
        todoList.setName(request.getName());
        TodoList createdTodoList = todoListService.createTodoList(todoList);
        return new ResponseEntity<>(todoListMapper.toDto(createdTodoList), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TodoListDto> updateTodoList(@PathVariable Long id, @RequestBody TodoListDto todoListDto) {
        TodoList todoList = todoListMapper.toEntity(todoListDto);
        return todoListService.updateTodoList(id, todoList)
                .map(updatedTodoList -> new ResponseEntity<>(todoListMapper.toDto(updatedTodoList), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodoList(@PathVariable Long id) {
        boolean deleted = todoListService.deleteTodoList(id);
        return deleted ? 
                new ResponseEntity<>(HttpStatus.NO_CONTENT) : 
                new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}