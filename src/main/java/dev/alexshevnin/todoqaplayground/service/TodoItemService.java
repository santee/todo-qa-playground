package dev.alexshevnin.todoqaplayground.service;

import dev.alexshevnin.todoqaplayground.model.TodoItem;
import dev.alexshevnin.todoqaplayground.model.TodoList;
import dev.alexshevnin.todoqaplayground.repository.TodoItemRepository;
import dev.alexshevnin.todoqaplayground.repository.TodoListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoItemService {

    private final TodoItemRepository todoItemRepository;
    private final TodoListRepository todoListRepository;

    @Autowired
    public TodoItemService(TodoItemRepository todoItemRepository, TodoListRepository todoListRepository) {
        this.todoItemRepository = todoItemRepository;
        this.todoListRepository = todoListRepository;
    }

    public List<TodoItem> getAllTodoItems() {
        return todoItemRepository.findAll();
    }

    public List<TodoItem> getTodoItemsByListId(Long listId) {
        return todoItemRepository.findByTodoListId(listId);
    }

    public Optional<TodoItem> getTodoItemById(Long id) {
        return todoItemRepository.findById(id);
    }

    public Optional<TodoItem> createTodoItem(Long listId, TodoItem todoItem) {
        return todoListRepository.findById(listId)
                .map(todoList -> {
                    todoItem.setTodoList(todoList);
                    return todoItemRepository.save(todoItem);
                });
    }

    public Optional<TodoItem> updateTodoItem(Long id, TodoItem todoItemDetails) {
        return todoItemRepository.findById(id)
                .map(existingItem -> {
                    existingItem.setTitle(todoItemDetails.getTitle());
                    existingItem.setDescription(todoItemDetails.getDescription());
                    existingItem.setCompleted(todoItemDetails.isCompleted());
                    return todoItemRepository.save(existingItem);
                });
    }

    
    public Optional<TodoItem> toggleTodoItemCompletion(Long id) {
        return todoItemRepository.findById(id)
                .map(existingItem -> {
                    existingItem.setCompleted(!existingItem.isCompleted());
                    return todoItemRepository.save(existingItem);
                });
    }

    public boolean deleteTodoItem(Long id) {
        return todoItemRepository.findById(id)
                .map(todoItem -> {
                    todoItemRepository.delete(todoItem);
                    return true;
                })
                .orElse(false);
    }
}