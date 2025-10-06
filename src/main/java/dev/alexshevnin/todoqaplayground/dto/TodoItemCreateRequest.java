package dev.alexshevnin.todoqaplayground.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TodoItemCreateRequest {
    private String title;
    private String description;
}