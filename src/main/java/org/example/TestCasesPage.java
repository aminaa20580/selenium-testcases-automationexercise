package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TestCasesPage extends BasePage{
    public TestCasesPage(WebDriver driver) {
        super(driver);
    }
    By testCasesBut = By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[5]/a");
    By testCasesText = By.xpath("//*[@id=\"form\"]/div/div[1]/div/h2/b");


    public void homePageVisible ()
    {
        verifyPageTitleContains("Automation Exercise");
    }
    public void clickTestCases () {
        safeClick(testCasesBut);
    }
    public void navigation () {
        verifyVisible(testCasesText, "Text Not Found");
    }

}
