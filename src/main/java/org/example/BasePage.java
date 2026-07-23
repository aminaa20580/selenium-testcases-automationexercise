package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import javax.swing.*;
import java.time.Duration;

import static utils.RemoveAds.removeAds;

public class BasePage {

    protected WebDriver driver;
    private final WebDriverWait wait;

    public BasePage (WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }
    
    public void type (By by, String text) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(by)).sendKeys(text);
    }

    protected void alertAccept () {
        Alert alert = driver.switchTo().alert();
        driver.switchTo().alert().accept();
    }

    protected void safeClick (By by) {
       try {
            driver.findElement(by).click();
            if (driver.getCurrentUrl().contains("google_vignette")){
                driver.navigate().back();
                driver.findElement(by).click();
            }

        }
       catch (ElementClickInterceptedException e) {

           removeAds(driver);
           WebElement element = driver.findElement(by);
           ( (JavascriptExecutor) driver ).executeScript("arguments[0].click()", element);
       }

    }
    protected void click (By by) {
        driver.findElement(by).click();
    }

//    For Text visible
    public void verifyVisible(By by, String message) {
        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(by))
                        .isDisplayed(),
                message
        );
    }
//    For Page Titles
    public void verifyPageTitleContains(String expectedTitle) {
        Assert.assertTrue(
                driver.getTitle().contains(expectedTitle),
                "Page title is incorrect"
        );
    }

}
