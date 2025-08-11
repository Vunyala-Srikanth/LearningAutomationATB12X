package org.automation.ex02_Selenium_Basics;


import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestSelenium09_Assertion_TestNG {
    @Description("Open the URL")
    @Test
    public void test(){
        WebDriver driver = new FirefoxDriver();
        driver.get("https:www.google.com");

        //Testng

        Assert.assertEquals(driver.getCurrentUrl(),"https:www.google.com");
// // AssertJ Validation
        driver.quit();

    }

}
