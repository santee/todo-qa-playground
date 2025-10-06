package dev.alexshevnin.todoqaplayground.mapper;

import dev.alexshevnin.todoqaplayground.dto.TodoListDto;
import dev.alexshevnin.todoqaplayground.model.TodoList;
import org.springframework.stereotype.Component;

@Component
public class TodoListMapper {

    public TodoListDto toDto(TodoList todoList) {
        TodoListDto dto = new TodoListDto();
        dto.setId(todoList.getId());
        dto.setName(todoList.getName());
        dto.setCreatedAt(todoList.getCreatedAt());
        dto.setItemCount(todoList.getItems() != null ? todoList.getItems().size() : 0);
        return dto;
    }

    public TodoList toEntity(TodoListDto dto) {
        TodoList todoList = new TodoList();
        todoList.setId(dto.getId());
        todoList.setName(dto.getName());
        todoList.setCreatedAt(dto.getCreatedAt());
        return todoList;
    }
}