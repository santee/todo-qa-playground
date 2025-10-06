package dev.alexshevnin.todoqaplayground.frontend.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object for the main Todo App page.
 * Contains methods to interact with the main page elements.
 */
public class TodoAppPage extends BasePage {
    
    // Element locators
    private static final String APP_HEADER = "app-header";
    private static final String TODO_LISTS_TITLE = "todo-lists-title";
    private static final String CREATE_LIST_FORM = "create-list-form";
    private static final String NEW_LIST_INPUT = "new-list-input";
    private static final String CREATE_LIST_BUTTON = "create-list-button";
    private static final String TODO_LISTS = "todo-lists";
    private static final String EMPTY_STATE = "empty-state";
    private static final String ERROR_MESSAGE = "error-message";
    
    /**
     * Constructor for TodoAppPage
     * @param driver WebDriver instance
     */
    public TodoAppPage(WebDriver driver, int port) {
        super(driver, port);
    }
    
    /**
     * Navigate to the Todo App main page
     * @param baseUrl the base URL of the application
     */
    public void navigateToTodoApp(String baseUrl) {
        navigateTo(baseUrl);
    }

    public void navigateToTodoApp() {
        navigateToDefaultUrl();
    }
    
    /**
     * Get the header text of the Todo App
     * @return the header text
     */
    public String getHeaderText() {
        return getTextByTestId(APP_HEADER);
    }
    
    /**
     * Get the title text of the Todo Lists section
     * @return the title text
     */
    public String getTodoListsTitleText() {
        return getTextByTestId(TODO_LISTS_TITLE);
    }
    
    /**
     * Create a new todo list
     * @param listName the name of the new list
     */
    public void createTodoList(String listName) {
        WebElement input = findByTestId(NEW_LIST_INPUT);
        input.clear();
        input.sendKeys(listName);
        clickByTestId(CREATE_LIST_BUTTON);
    }
    
    /**
     * Check if todo lists are displayed
     * @return true if todo lists are displayed, false otherwise
     */
    public boolean areTodoListsDisplayed() {
        return elementExistsByTestId(TODO_LISTS);
    }
    
    /**
     * Check if empty state message is displayed
     * @return true if empty state message is displayed, false otherwise
     */
    public boolean isEmptyStateDisplayed() {
        return elementExistsByTestId(EMPTY_STATE);
    }
    
    /**
     * Get the error message text if displayed
     * @return the error message text or null if not displayed
     */
    public String getErrorMessage() {
        if (elementExistsByTestId(ERROR_MESSAGE)) {
            return getTextByTestId(ERROR_MESSAGE);
        }
        return null;
    }
    
    /**
     * Click on a todo list by its ID
     * @param listId the ID of the todo list
     */
    public void clickOnTodoList(String listId) {
        clickByTestId("list-link-" + listId);
    }
    
    /**
     * Delete a todo list by its ID
     * @param listId the ID of the todo list
     */
    public void deleteTodoList(String listId) {
        clickByTestId("delete-list-" + listId);
    }
}