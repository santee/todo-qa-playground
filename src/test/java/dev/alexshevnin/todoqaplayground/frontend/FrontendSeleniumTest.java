package dev.alexshevnin.todoqaplayground.frontend;

import dev.alexshevnin.todoqaplayground.frontend.pageobjects.TodoAppPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class FrontendSeleniumTest {

    @LocalServerPort
    private int port;

    private WebDriver driver;

    @BeforeAll
    public static void setupClass() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    public void setupTest() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        
        driver = new ChromeDriver(options);
    }

    @AfterEach
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testFrontendHelloMessage() {
        // Create TodoAppPage instance
        TodoAppPage todoAppPage = new TodoAppPage(driver, port);
        
        // Navigate to the application
        todoAppPage.navigateToTodoApp();
        
        // Get the header text using the PageObject
        String headerText = todoAppPage.getHeaderText();
        
        // Verify it contains the expected text
        assertTrue(headerText.contains("Todo App"),
                "Header should contain 'Todo App' but was: " + headerText);
    }
    
    @Test
    public void testTodoAppHeaderContent() {
        // Create TodoAppPage instance
        TodoAppPage todoAppPage = new TodoAppPage(driver, port);
        
        // Navigate to the application
        todoAppPage.navigateToTodoApp();
        
        // Get the header text using the PageObject
        String headerText = todoAppPage.getHeaderText();
        
        // Verify the exact header text
        assertEquals("Todo App", headerText,
                "Header text should be exactly 'Todo App' but was: " + headerText);
    }
}