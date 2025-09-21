package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class C05_DependencyTesting {

// 2. Create a
//    @BeforeClass method to set up WebDriver
// 3. Create the following dependent test chain:
//    openYahoo() - Navigate to Yahoo
//    openBing() - Navigate to Bing (depends on Yahoo test)
//    openDuckDuckGo() - Navigate to DuckDuckGo (depends on Bing test)
// 4. Add intentional failure in Yahoo test and observe behavior
// 5. Create
//    @AfterClass method to close driver
WebDriver driver;

    @BeforeClass
    void besfor(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    @Test
    void openYahoo(){
        driver.get("https://www.yahoo.com");

    }
    @Test(dependsOnMethods =   {"openYahoo"})
    void openBing(){
        driver.get("https://www.bing.com");
        Assert.assertEquals(false, "This will fail");

    }
    @Test(dependsOnMethods =   {"openBing"})
    void openDuckDuckGo(){
        driver.get("https://www.yahoo.com");


    }
    @AfterClass
    void after(){
        driver.close();
    }

}
