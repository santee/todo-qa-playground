package dev.alexshevnin.todoqaplayground.frontend.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Base class for all Page Objects.
 * Contains common methods used across different pages.
 */
public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected String defaultPageUrl;
    
    public BasePage(WebDriver driver, String defaultPageUrl) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.defaultPageUrl = defaultPageUrl;
    }

    public BasePage(WebDriver driver, int port) {
        this(driver, "http://localhost:" + port);
    }
    
    /**
     * Navigate to a specific URL
     * @param url the URL to navigate to
     */
    public void navigateTo(String url) {
        driver.get(url);
    }

    public void navigateToDefaultUrl() {
        navigateTo(defaultPageUrl);
    }
    
    /**
     * Find element by test ID
     * @param testId the test ID attribute value
     * @return the WebElement with the specified test ID
     */
    protected WebElement findByTestId(String testId) {
        return driver.findElement(By.cssSelector("[data-testid='" + testId + "']"));
    }
    
    /**
     * Find elements by test ID prefix
     * @param testIdPrefix the test ID attribute prefix
     * @return list of WebElements with the specified test ID prefix
     */
    protected List<WebElement> findElementsByTestIdPrefix(String testIdPrefix) {
        return driver.findElements(By.cssSelector("[data-testid^='" + testIdPrefix + "']"));
    }
    
    /**
     * Wait for element with test ID to be visible
     * @param testId the test ID attribute value
     * @return the WebElement with the specified test ID
     */
    protected WebElement waitForElementByTestId(String testId) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-testid='" + testId + "']")));
    }
    
    /**
     * Wait for element with test ID to be clickable
     * @param testId the test ID attribute value
     * @return the WebElement with the specified test ID
     */
    protected WebElement waitForElementToBeClickable(String testId) {
        return wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[data-testid='" + testId + "']")));
    }
    
    /**
     * Wait for element with test ID to be present in DOM
     * @param testId the test ID attribute value
     * @return the WebElement with the specified test ID
     */
    protected WebElement waitForElementToBePresent(String testId) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("[data-testid='" + testId + "']")));
    }
    
    /**
     * Wait for element with test ID to disappear
     * @param testId the test ID attribute value
     * @return true if the element is no longer visible
     */
    protected boolean waitForElementToDisappear(String testId) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("[data-testid='" + testId + "']")));
    }
    
    /**
     * Wait for elements with test ID prefix to be present
     * @param testIdPrefix the test ID attribute prefix
     * @return list of WebElements with the specified test ID prefix
     */
    protected List<WebElement> waitForElementsByTestIdPrefix(String testIdPrefix) {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.cssSelector("[data-testid^='" + testIdPrefix + "']")));
    }
    
    /**
     * Wait for a condition to be true
     * @param condition the condition to wait for
     * @return the result of the condition
     */
    protected <T> T waitFor(ExpectedCondition<T> condition) {
        return wait.until(condition);
    }
    
    /**
     * Get text from element with test ID
     * @param testId the test ID attribute value
     * @return the text content of the element
     */
    protected String getTextByTestId(String testId) {
        return waitForElementByTestId(testId).getText();
    }
    
    /**
     * Click on element with test ID
     * @param testId the test ID attribute value
     */
    protected void clickByTestId(String testId) {
        waitForElementToBeClickable(testId).click();
    }
    
    /**
     * Check if element with test ID exists
     * @param testId the test ID attribute value
     * @return true if element exists, false otherwise
     */
    protected boolean elementExistsByTestId(String testId) {
        try {
            return driver.findElements(By.cssSelector("[data-testid='" + testId + "']")).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Check if element with test ID exists with wait
     * @param testId the test ID attribute value
     * @return true if element exists within wait time, false otherwise
     */
    protected boolean waitForElementExists(String testId) {
        try {
            waitForElementToBePresent(testId);
            return true;
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }
}