package org.automation.Ex01_Seleniumbasics;

//import jdk.jfr.Description;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Testselenium2 {
   // @Description("Open the app.vwo.com and Verify the Current url!")
    @Test

    public void test_selenium2() throws InterruptedException {
        //open the url
        FirefoxDriver driver = new FirefoxDriver();
        // new EdgeDriver(); -> POST Request(Browser Driver) (localhost:XXXXX),
        // Create New Session Endpoint - 16 digit Unique ID is also created.


        // get the title
        //         // Navigate the URL -> HTTP GET the URL
        Thread.sleep(5000);
        driver.get("https://app.vwo.com");

        Assert.assertEquals(driver.getCurrentUrl(),"https://app.vwo.com/#/login");
        driver.quit();
    }
}
