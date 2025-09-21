package tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utilities.TestBase;

public class HardAssertionsPractice extends TestBase {
//1. Navigate to https://claruswaysda.github.io/signIn.html
//            2. Enter username: "admin"
//            3. Enter password: "123"
//            4. Click Submit button
//5. Use hard assertions to verify:
//    New page URL is "https://claruswaysda.github.io/signIn.html"
//    Page contains text "Employee Table

@Test
    void test(){
    driver.get("https://claruswaysda.github.io/signIn.html");
    driver.findElement(By.id("username")).sendKeys("admin");
    driver.findElement(By.id("password")).sendKeys("123", Keys.ENTER);
    String url = driver.getCurrentUrl();
    String text=driver.findElement(By.id("employeeHeader")).getText();
    Assert.assertEquals(url,"https://claruswaysda.github.io/signIn.html","not eqaul");
    Assert.assertEquals(text,"Employee Table","not eqaul");

}

}
