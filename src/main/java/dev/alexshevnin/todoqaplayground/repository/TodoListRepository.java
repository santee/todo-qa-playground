package dev.alexshevnin.todoqaplayground.repository;

import dev.alexshevnin.todoqaplayground.model.TodoList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoListRepository extends JpaRepository<TodoList, Long> {
}