package dev.alexshevnin.todoqaplayground.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TodoListDto {
    private Long id;
    private String name;
    private LocalDateTime createdAt;
    private int itemCount;
}