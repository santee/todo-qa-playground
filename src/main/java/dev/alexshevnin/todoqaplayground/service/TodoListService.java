package dev.alexshevnin.todoqaplayground.service;

import dev.alexshevnin.todoqaplayground.model.TodoList;
import dev.alexshevnin.todoqaplayground.repository.TodoListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoListService {

    private final TodoListRepository todoListRepository;

    @Autowired
    public TodoListService(TodoListRepository todoListRepository) {
        this.todoListRepository = todoListRepository;
    }

    public List<TodoList> getAllTodoLists() {
        return todoListRepository.findAll();
    }

    public Optional<TodoList> getTodoListById(Long id) {
        return todoListRepository.findById(id);
    }

    public TodoList createTodoList(TodoList todoList) {
        return todoListRepository.save(todoList);
    }

    public Optional<TodoList> updateTodoList(Long id, TodoList todoListDetails) {
        return todoListRepository.findById(id)
                .map(existingList -> {
                    existingList.setName(todoListDetails.getName());
                    return todoListRepository.save(existingList);
                });
    }

    public boolean deleteTodoList(Long id) {
        return todoListRepository.findById(id)
                .map(todoList -> {
                    todoListRepository.delete(todoList);
                    return true;
                })
                .orElse(false);
    }
}