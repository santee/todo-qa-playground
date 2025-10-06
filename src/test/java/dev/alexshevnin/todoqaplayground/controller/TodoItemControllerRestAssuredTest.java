package dev.alexshevnin.todoqaplayground.controller;

import dev.alexshevnin.todoqaplayground.TodoQaPlaygroundApplication;
import dev.alexshevnin.todoqaplayground.dto.TodoItemCreateRequest;
import dev.alexshevnin.todoqaplayground.dto.TodoItemDto;
import dev.alexshevnin.todoqaplayground.model.TodoItem;
import dev.alexshevnin.todoqaplayground.model.TodoList;
import dev.alexshevnin.todoqaplayground.repository.TodoItemRepository;
import dev.alexshevnin.todoqaplayground.repository.TodoListRepository;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.ActiveProfiles;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@ActiveProfiles("test")
public class TodoItemControllerRestAssuredTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TodoListRepository todoListRepository;

    @Autowired
    private TodoItemRepository todoItemRepository;

    @BeforeEach
    public void setUp() {
        RestAssured.port = port;
        RestAssured.basePath = "/api";
        
        // Clean the repositories before each test
        todoItemRepository.deleteAll();
        todoListRepository.deleteAll();
    }

}