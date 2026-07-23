package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import javax.swing.*;
import java.util.List;

public class ProductsPage extends BasePage {
    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    By productsBut = By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[2]/a");
    By allProductsTest = By.xpath("/html/body/section[2]/div/div/div[2]/div/h2");
    By productList = By.xpath("/html/body/section[2]/div/div/div[2]/div");
    By viewProduct = By.xpath("/html/body/section[2]/div/div/div[2]/div/div[2]/div/div[2]/ul/li/a");
    By productName = By.xpath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/h2");
    By category = By.xpath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/p[1]");
    By price = By.xpath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/span/span");
    By available = By.xpath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/p[2]");
    By condition = By.xpath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/p[3]");
    By brand = By.xpath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/p[4]");
    By searchField = By.xpath("//*[@id=\"search_product\"]");
    By searchedProductTest = By.xpath("/html/body/section[2]/div/div/div[2]/div/h2");
    By searchBut = By.id("submit_search");

    //    Footer
    By scrollingSection = By.xpath("//*[@id=\"footer\"]/div[1]/div/div/div[2]/div");
    By SubscriptionText = By.xpath("//*[@id=\"footer\"]/div[1]/div/div/div[2]/div/h2");
    By emailField = By.xpath("//*[@id=\"susbscribe_email\"]");
    By arrow = By.id("subscribe");

    public void homePageVisible() {
        verifyPageTitleContains("Automation Exercise");
    }

    public void clickProducts() {
        safeClick(productsBut);
    }

    public void productPageNavigation() {
        verifyVisible(allProductsTest, "Not Found");
    }

    public void productListVisible() {
        verifyVisible(productList, "Products list is not visible");
    }

    public void clickViewProduct() {
        safeClick(viewProduct);
        verifyVisible(productName,
                "Product name is not visible");

        verifyVisible(category,
                "Category is not visible");

        verifyVisible(price,
                "Price is not visible");

        verifyVisible(available,
                "Availability is not visible");

        verifyVisible(condition,
                "Condition is not visible");

        verifyVisible(brand,
                "Brand is not visible");


    }

    public void searchProduct(String productName) {
        type(searchField, productName);
        safeClick(searchBut);
    }

    public void verifySearchedProductsVisible() {
        verifyVisible(searchedProductTest, "Searched Products");
    }

    public void verifyProductsRelatedToSearch(String searchTerm) {
        List<WebElement> products = driver.findElements(productList);

        Assert.assertTrue(products.size() > 0,
                " No products found for: " + searchTerm);

        for (WebElement product : products) {
            String productName = product.getText().toLowerCase();
            Assert.assertTrue(productName.contains(searchTerm.toLowerCase()),
                    " Product not related to search: " + product.getText());
            System.out.println(" Product found: " + product.getText());
        }
        System.out.println(" All " + products.size() +
                " products are related to search: " + searchTerm);


    }

    public void scrollToFooter() {
        WebElement footerElement = driver.findElement(scrollingSection);
        Actions actions = new Actions(driver);
        actions.scrollToElement(footerElement).perform();
        verifyVisible(SubscriptionText, "Text Not Valid");
        type(emailField, "amina@gmail.com");
        safeClick(arrow);

    }
    public void verifySuccessMessage() {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        String messageText = (String) js.executeScript(
                "return document.getElementById('success-subscribe').innerText;");

        Assert.assertEquals(messageText,
                "You have been successfully subscribed!",
                " Success message not correct!");
    }
}


