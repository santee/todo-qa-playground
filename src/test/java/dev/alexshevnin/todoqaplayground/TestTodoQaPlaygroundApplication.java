package dev.alexshevnin.todoqaplayground;

import org.springframework.boot.SpringApplication;

public class TestTodoQaPlaygroundApplication {

    public static void main(String[] args) {
        SpringApplication.from(TodoQaPlaygroundApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
