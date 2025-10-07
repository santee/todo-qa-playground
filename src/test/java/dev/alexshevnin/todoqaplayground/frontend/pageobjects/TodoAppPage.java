package dev.alexshevnin.todoqaplayground.frontend.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;
import java.util.ArrayList;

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

    public TodoAppPage(WebDriver driver, String baseUrl) {
        super(driver, baseUrl);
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
        // Wait for the input element to be visible
        WebElement input = waitForElementByTestId(NEW_LIST_INPUT);
        input.clear();
        input.sendKeys(listName);
        
        // Wait for the create button to be clickable
        WebElement createButton = waitForElementToBeClickable(CREATE_LIST_BUTTON);
        createButton.click();
        
        // Wait for the list to be created - either the todo lists container appears or empty state disappears
        if (elementExistsByTestId(EMPTY_STATE)) {
            waitForElementToDisappear(EMPTY_STATE);
        } else {
            waitForElementExists(TODO_LISTS);
        }
    }
    
    /**
     * Check if todo lists are displayed
     * @return true if todo lists are displayed, false otherwise
     */
    public boolean areTodoListsDisplayed() {
        try {
            // Use explicit wait to check if the element exists
            return waitForElementExists(TODO_LISTS);
        } catch (Exception e) {
            System.out.println("Error checking if todo lists are displayed: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Check if empty state message is displayed
     * @return true if empty state message is displayed, false otherwise
     */
    public boolean isEmptyStateDisplayed() {
        try {
            // Use explicit wait to check if the element exists
            return waitForElementExists(EMPTY_STATE);
        } catch (Exception e) {
            System.out.println("Error checking if empty state is displayed: " + e.getMessage());
            return false;
        }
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
     * @return a new TodoListDetailPage instance
     */
    public TodoListDetailPage clickOnTodoList(String listId) {
        try {
            // Wait for the element to be clickable
            WebElement listLink = waitForElementToBeClickable("list-link-" + listId);
            listLink.click();
            
            // Wait for navigation to complete by waiting for the back button to appear
            // This indicates we're on the detail page
            waitFor(ExpectedConditions.urlContains("/lists/" + listId));
            
            // Return a new TodoListDetailPage instance
            return new TodoListDetailPage(driver, defaultPageUrl, listId);
        } catch (Exception e) {
            System.out.println("Error clicking on todo list: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to navigate to todo list detail page", e);
        }
    }
    
    /**
     * Delete a todo list by its ID
     * @param listId the ID of the todo list
     */
    public void deleteTodoList(String listId) {
        try {
            String listItemTestId = "todo-list-item-" + listId;
            
            // Wait for the element to be clickable
            WebElement deleteButton = waitForElementToBeClickable("delete-list-" + listId);
            deleteButton.click();
            
            // Wait for the list item to disappear, confirming deletion
            waitForElementToDisappear(listItemTestId);
        } catch (Exception e) {
            System.out.println("Error deleting todo list: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Get all todo list items
     * @return list of WebElements representing todo list items
     */
    public List<WebElement> getAllTodoListItems() {
        try {
            // Use the waitForElementsByTestIdPrefix method from BasePage
            return waitForElementsByTestIdPrefix("todo-list-item-");
        } catch (Exception e) {
            System.out.println("Error getting todo list items: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    /**
     * Get all delete list buttons
     * @return list of WebElements representing delete list buttons
     */
    public List<WebElement> getAllDeleteListButtons() {
        try {
            return driver.findElements(By.cssSelector("[data-testid^='delete-list-']"));
        } catch (Exception e) {
            System.out.println("Error getting delete list buttons: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    /**
     * Find a todo list item by name
     * @param listName the name of the list to find
     * @return the WebElement for the list item, or null if not found
     */
    public WebElement findTodoListItemByName(String listName) {
        List<WebElement> listItems = getAllTodoListItems();
        for (WebElement listItem : listItems) {
            if (listItem.getText().contains(listName)) {
                return listItem;
            }
        }
        return null;
    }
    
    /**
     * Get the ID of a todo list from its list item element
     * @param listItem the WebElement representing the list item
     * @return the ID of the todo list
     */
    public String getListIdFromListItem(WebElement listItem) {
        String testId = listItem.getAttribute("data-testid");
        return testId.replace("todo-list-item-", "");
    }
    
    /**
     * Find a todo list ID by name
     * @param listName the name of the list to find
     * @return the ID of the todo list, or null if not found
     */
    public String findTodoListIdByName(String listName) {
        WebElement listItem = findTodoListItemByName(listName);
        if (listItem != null) {
            return getListIdFromListItem(listItem);
        }
        return null;
    }
    
    /**
     * Check if the create list button is enabled
     * @return true if the button is enabled, false otherwise
     */
    public boolean isCreateListButtonEnabled() {
        try {
            WebElement button = driver.findElement(By.cssSelector("[data-testid='create-list-button']"));
            return button.isEnabled();
        } catch (Exception e) {
            System.out.println("Error checking if create list button is enabled: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Delete all todo lists
     */
    public void deleteAllTodoLists() {
        try {
            // Keep deleting lists until none are left
            while (true) {
                List<WebElement> deleteButtons = getAllDeleteListButtons();
                System.out.println("Found " + deleteButtons.size() + " delete buttons");
                
                if (deleteButtons.isEmpty()) {
                    break;
                }
                
                // Get the first delete button's parent list item ID
                WebElement deleteButton = deleteButtons.get(0);
                String buttonId = deleteButton.getAttribute("data-testid");
                String listId = buttonId.replace("delete-list-", "");
                String listItemTestId = "todo-list-item-" + listId;
                
                // Click the delete button
                deleteButton.click();
                
                // Wait for this specific list item to disappear
                waitForElementToDisappear(listItemTestId);
            }
            
            // Refresh the page to ensure we're in a clean state
            driver.navigate().refresh();
            
            // Wait for the page to load by waiting for the header
            waitForElementByTestId(APP_HEADER);
            
            // Check if we have the empty state now
            waitForElementExists(EMPTY_STATE);
        } catch (Exception e) {
            System.out.println("Error deleting all todo lists: " + e.getMessage());
            e.printStackTrace();
        }
    }
}