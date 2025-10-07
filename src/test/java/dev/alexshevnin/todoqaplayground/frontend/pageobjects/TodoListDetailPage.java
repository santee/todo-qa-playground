package dev.alexshevnin.todoqaplayground.frontend.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

/**
 * Page Object for the Todo List Detail page.
 * Contains methods to interact with todo items within a specific list.
 */
public class TodoListDetailPage extends BasePage {
    
    // Element locators
    private static final String BACK_BUTTON = "back-button";
    private static final String TODO_LIST_NAME = "todo-list-name";
    private static final String NEW_ITEM_TITLE = "new-item-title";
    private static final String NEW_ITEM_DESCRIPTION = "new-item-description";
    private static final String CREATE_ITEM_BUTTON = "create-item-button";
    private static final String TODO_ITEMS = "todo-items";
    private static final String EMPTY_ITEMS_STATE = "empty-items-state";
    private static final String ERROR_MESSAGE = "error-message";
    
    private final String listId;
    
    /**
     * Constructor for TodoListDetailPage
     * @param driver WebDriver instance
     * @param port server port
     * @param listId ID of the todo list
     */
    public TodoListDetailPage(WebDriver driver, int port, String listId) {
        super(driver, port);
        this.listId = listId;
    }

    public TodoListDetailPage(WebDriver driver, String url, String listId) {
        super(driver, url);
        this.listId = listId;
    }
    
    /**
     * Navigate to the Todo List Detail page
     */
    public void navigateToListDetail() {
        navigateTo(defaultPageUrl + "/lists/" + listId);
    }
    
    /**
     * Get the todo list name
     * @return the name of the todo list
     */
    public String getListName() {
        return getTextByTestId(TODO_LIST_NAME);
    }
    
    /**
     * Create a new todo item
     * @param title the title of the new item
     * @param description the description of the new item (optional)
     */
    public void createTodoItem(String title, String description) {
        try {
            // Wait for the title input to be visible
            WebElement titleInput = waitForElementByTestId(NEW_ITEM_TITLE);
            titleInput.clear();
            titleInput.sendKeys(title);
            
            if (description != null && !description.isEmpty()) {
                // Wait for the description input to be visible
                WebElement descInput = waitForElementByTestId(NEW_ITEM_DESCRIPTION);
                descInput.clear();
                descInput.sendKeys(description);
            }
            
            // Wait for the create button to be clickable
            WebElement createButton = waitForElementToBeClickable(CREATE_ITEM_BUTTON);
            createButton.click();
            
            // Wait for the item to be created - either the todo items container appears or empty state disappears
            if (elementExistsByTestId(EMPTY_ITEMS_STATE)) {
                waitForElementToDisappear(EMPTY_ITEMS_STATE);
            }
            
            // Wait for the todo items container to be visible
            waitForElementExists(TODO_ITEMS);
        } catch (Exception e) {
            System.out.println("Error creating todo item: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Create a new todo item with title only
     * @param title the title of the new item
     */
    public void createTodoItem(String title) {
        createTodoItem(title, null);
    }
    
    /**
     * Check if todo items are displayed
     * @return true if todo items are displayed, false otherwise
     */
    public boolean areTodoItemsDisplayed() {
        try {
            // Use explicit wait to check if the element exists
            return waitForElementExists(TODO_ITEMS);
        } catch (Exception e) {
            System.out.println("Error checking if todo items are displayed: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Check if empty state message for items is displayed
     * @return true if empty state message is displayed, false otherwise
     */
    public boolean isEmptyItemsStateDisplayed() {
        try {
            // Use explicit wait to check if the element exists
            return waitForElementExists(EMPTY_ITEMS_STATE);
        } catch (Exception e) {
            System.out.println("Error checking if empty items state is displayed: " + e.getMessage());
            e.printStackTrace();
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
     * Toggle completion status of a todo item
     * @param itemId the ID of the todo item
     */
    public void toggleTodoItemCompletion(String itemId) {
        try {
            String itemTestId = "todo-item-" + itemId;
            boolean isCurrentlyCompleted = isTodoItemCompleted(itemId);
            
            // Wait for the checkbox to be clickable
            WebElement checkbox = waitForElementToBeClickable("item-checkbox-" + itemId);
            checkbox.click();
            
            // Wait for the item's completed status to change
            if (isCurrentlyCompleted) {
                // Wait for the "completed" class to be removed
                waitFor(ExpectedConditions.not(
                    ExpectedConditions.attributeContains(
                        By.cssSelector("[data-testid='" + itemTestId + "']"), 
                        "class", 
                        "completed"
                    )
                ));
            } else {
                // Wait for the "completed" class to be added
                waitFor(ExpectedConditions.attributeContains(
                    By.cssSelector("[data-testid='" + itemTestId + "']"), 
                    "class", 
                    "completed"
                ));
            }
        } catch (Exception e) {
            System.out.println("Error toggling todo item completion: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Delete a todo item
     * @param itemId the ID of the todo item
     */
    public void deleteTodoItem(String itemId) {
        try {
            String itemTestId = "todo-item-" + itemId;
            
            // Wait for the delete button to be clickable
            WebElement deleteButton = waitForElementToBeClickable("delete-item-" + itemId);
            deleteButton.click();
            
            // Wait for the item to disappear, confirming deletion
            waitForElementToDisappear(itemTestId);
        } catch (Exception e) {
            System.out.println("Error deleting todo item: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Check if a todo item is completed
     * @param itemId the ID of the todo item
     * @return true if the item is completed, false otherwise
     */
    public boolean isTodoItemCompleted(String itemId) {
        try {
            // Wait for the item to be visible
            WebElement item = waitForElementByTestId("todo-item-" + itemId);
            return item.getAttribute("class").contains("completed");
        } catch (Exception e) {
            System.out.println("Error checking if todo item is completed: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Get the title of a todo item
     * @param itemId the ID of the todo item
     * @return the title of the todo item
     */
    public String getTodoItemTitle(String itemId) {
        try {
            // Wait for the item to be visible
            WebElement item = waitForElementByTestId("todo-item-" + itemId);
            return item.findElement(By.tagName("h4")).getText();
        } catch (Exception e) {
            System.out.println("Error getting todo item title: " + e.getMessage());
            e.printStackTrace();
            return "";
        }
    }
    
    /**
     * Get the description of a todo item
     * @param itemId the ID of the todo item
     * @return the description of the todo item or null if not present
     */
    public String getTodoItemDescription(String itemId) {
        try {
            // Check if the description element exists
            if (driver.findElements(By.cssSelector("[data-testid='item-description-" + itemId + "']")).size() > 0) {
                // Wait for the description to be visible
                WebElement description = waitForElementByTestId("item-description-" + itemId);
                return description.getText();
            }
            return null;
        } catch (Exception e) {
            System.out.println("Error getting todo item description: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Navigate back to the todo lists page
     * @return a new TodoAppPage instance
     */
    public TodoAppPage navigateBackToLists() {
        try {
            // Wait for the back button to be clickable
            WebElement backButton = waitForElementToBeClickable(BACK_BUTTON);
            backButton.click();
            
            // Wait for navigation to complete by waiting for the todo lists title to appear
            waitFor(ExpectedConditions.urlContains("/"));
            waitFor(ExpectedConditions.not(ExpectedConditions.urlContains("/lists/")));
            
            // Return a new TodoAppPage instance
            return new TodoAppPage(driver, defaultPageUrl);
        } catch (Exception e) {
            System.out.println("Error navigating back to lists: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to navigate back to todo lists page", e);
        }
    }
    
    /**
     * Get all todo item IDs
     * @return list of todo item IDs
     */
    public List<String> getAllTodoItemIds() {
        try {
            // Check if todo items are displayed with explicit wait
            if (!areTodoItemsDisplayed()) {
                return List.of();
            }
            
            // Use the waitForElementsByTestIdPrefix method from BasePage
            List<WebElement> items = waitForElementsByTestIdPrefix("todo-item-");
            return items.stream()
                    .map(item -> item.getAttribute("data-testid").replace("todo-item-", ""))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.out.println("Error getting all todo item IDs: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }
    
    /**
     * Get all todo items
     * @return list of WebElements representing todo items
     */
    public List<WebElement> getAllTodoItems() {
        try {
            return driver.findElements(By.cssSelector("[data-testid^='todo-item-']"));
        } catch (Exception e) {
            System.out.println("Error getting todo items: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    /**
     * Find a todo item by title
     * @param itemTitle the title of the item to find
     * @return the ID of the todo item, or null if not found
     */
    public String findTodoItemIdByTitle(String itemTitle) {
        List<String> itemIds = getAllTodoItemIds();
        for (String itemId : itemIds) {
            String title = getTodoItemTitle(itemId);
            if (title.equals(itemTitle)) {
                return itemId;
            }
        }
        return null;
    }
    
    /**
     * Check if the create item button is enabled
     * @return true if the button is enabled, false otherwise
     */
    public boolean isCreateItemButtonEnabled() {
        try {
            WebElement button = driver.findElement(By.cssSelector("[data-testid='create-item-button']"));
            return button.isEnabled();
        } catch (Exception e) {
            System.out.println("Error checking if create item button is enabled: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}