package dev.alexshevnin.todoqaplayground.frontend.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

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
     * Wait for element with test ID to be visible
     * @param testId the test ID attribute value
     * @return the WebElement with the specified test ID
     */
    protected WebElement waitForElementByTestId(String testId) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-testid='" + testId + "']")));
    }
    
    /**
     * Get text from element with test ID
     * @param testId the test ID attribute value
     * @return the text content of the element
     */
    protected String getTextByTestId(String testId) {
        return findByTestId(testId).getText();
    }
    
    /**
     * Click on element with test ID
     * @param testId the test ID attribute value
     */
    protected void clickByTestId(String testId) {
        findByTestId(testId).click();
    }
    
    /**
     * Check if element with test ID exists
     * @param testId the test ID attribute value
     * @return true if element exists, false otherwise
     */
    protected boolean elementExistsByTestId(String testId) {
        try {
            driver.findElement(By.cssSelector("[data-testid='" + testId + "']"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}