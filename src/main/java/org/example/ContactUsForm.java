package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class ContactUsForm extends BasePage {
    public ContactUsForm(WebDriver driver) {
        super(driver);
    }

    By contactUsBut = By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[8]/a");
    By getInTouchText = By.xpath("//*[@id=\"contact-page\"]/div[3]/div[1]/div/h2");
    By nameField = By.cssSelector("#contact-us-form > div:nth-child(2) > input");
    By emailField = By.cssSelector("#contact-us-form > div:nth-child(3) > input");
    By subjectField = By.xpath("//*[@id=\"contact-us-form\"]/div[3]/input");
    By messageField = By.id("message");
    By fileField = By.xpath("//*[@id=\"contact-us-form\"]/div[5]/input");
    By submitBut = By.cssSelector("#contact-us-form > div:nth-child(7) > input");
    By successMessage = By.xpath("//*[@id=\"contact-page\"]/div[3]/div[1]/div/div[2]");
    By homeBut = By.xpath("//*[@id=\"form-section\"]/a");
    public void homePageVisible() {
        verifyPageTitleContains("Automation Exercise");
    }
    public void clickContactUs () {
        safeClick(contactUsBut);
    }
    public void homeInTouchVisible (){
        verifyVisible(getInTouchText, "GET IN TOUCH");

    }
    public void allFields () {
        type(nameField,"Amina");
        type(emailField, "aminauhu48@gmail.com");
        type(subjectField, "Human Rights");
        type(messageField, "i am trying to contact");
        type(fileField,"C:\\Users\\it\\OneDrive\\Documents\\CV");
    }
    public void submit (){
        click(submitBut);
    }
public void contactUsAlert() {

        alertAccept();
}
public void verifySuccessMessage () {
    verifyVisible(successMessage,"Success! Your details not submitted successfully.");
}
public void clickingHomeBut () {
        safeClick(homeBut);
}


}
