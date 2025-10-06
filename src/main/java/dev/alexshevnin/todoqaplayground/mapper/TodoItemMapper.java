package dev.alexshevnin.todoqaplayground.mapper;

import dev.alexshevnin.todoqaplayground.dto.TodoItemDto;
import dev.alexshevnin.todoqaplayground.model.TodoItem;
import dev.alexshevnin.todoqaplayground.repository.TodoListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TodoItemMapper {

    private final TodoListRepository todoListRepository;

    @Autowired
    public TodoItemMapper(TodoListRepository todoListRepository) {
        this.todoListRepository = todoListRepository;
    }

    public TodoItemDto toDto(TodoItem todoItem) {
        TodoItemDto dto = new TodoItemDto();
        dto.setId(todoItem.getId());
        dto.setTitle(todoItem.getTitle());
        dto.setDescription(todoItem.getDescription());
        dto.setCompleted(todoItem.isCompleted());
        dto.setCreatedAt(todoItem.getCreatedAt());
        dto.setUpdatedAt(todoItem.getUpdatedAt());
        dto.setTodoListId(todoItem.getTodoList() != null ? todoItem.getTodoList().getId() : null);
        return dto;
    }

    public TodoItem toEntity(TodoItemDto dto) {
        TodoItem todoItem = new TodoItem();
        todoItem.setId(dto.getId());
        todoItem.setTitle(dto.getTitle());
        todoItem.setDescription(dto.getDescription());
        todoItem.setCompleted(dto.isCompleted());
        todoItem.setCreatedAt(dto.getCreatedAt());
        todoItem.setUpdatedAt(dto.getUpdatedAt());
        
        if (dto.getTodoListId() != null) {
            todoListRepository.findById(dto.getTodoListId())
                    .ifPresent(todoItem::setTodoList);
        }
        
        return todoItem;
    }
}