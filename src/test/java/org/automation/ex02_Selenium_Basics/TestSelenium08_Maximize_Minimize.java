package org.automation.ex02_Selenium_Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class TestSelenium08_Maximize_Minimize {
    @Test
    public void Test1(){
        WebDriver driver = new FirefoxDriver();
        driver.get("http:www.google.com");
        driver.manage().window().maximize();
        driver.manage().window().minimize();
        driver.quit();
    }


}
