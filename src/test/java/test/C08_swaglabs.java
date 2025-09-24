package test;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import utilities.TestBase;

public class C08_swaglabs extends TestBase {

    @Test
    @Parameters({"name","pass"})

    void test(@Optional("performance_glitch_user") String name,@Optional("secret_sauce") String pass){
        driver.get("https://www.saucedemo.com/v1/index.html");
        driver.findElement(By.id("user-name")).sendKeys(name);
        driver.findElement(By.id("password")).sendKeys(pass, Keys.ENTER);

        driver.findElement(By.xpath("//*[.='Products']")).isDisplayed();


    }

}
