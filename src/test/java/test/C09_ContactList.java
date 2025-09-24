package test;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import utilities.TestBase;

public class C09_ContactList extends TestBase {


    /*
        Go to https://thinking-tester-contact-list.herokuapp.com/
        Enter email as "johndoeSDA@yahoo.com" using parameter
        Enter password as "John.123" using parameter
        Create a contact using parameter(Only firstname and lastname)
        Assert the added contact.
        Make the group name "CL" for method and run it via group.
     */


    @Test(groups = {"CL"})
    @Parameters({"email","pass","first","last"})
    void contactListTest(@Optional("johndoeSDA@yahoo.com") String email, @Optional("John.123") String pass,@Optional("sadeem") String first,@Optional("alharthi") String last){
        driver.get("https://thinking-tester-contact-list.herokuapp.com/");
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("password")).sendKeys(pass, Keys.ENTER);

        driver.findElement(By.id("add-contact")).click();
        driver.findElement(By.id("firstName")).sendKeys(first);
        driver.findElement(By.id("lastName")).sendKeys(last,Keys.ENTER);

        String actualName = driver.findElement(By.xpath("//table//td[contains(text(),'" + first + " " + last + "')]")).getText();
        String expectedName = first + " " + last;

        Assert.assertEquals(actualName, expectedName, "Contact name did not match!");





    }

}