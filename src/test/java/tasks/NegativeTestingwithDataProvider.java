package tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utilities.TestBase;

public class NegativeTestingwithDataProvider  extends TestBase {
    /*
 Go to https://claruswaysda.github.io/signIn.html
 Do negative test with all scenarios
 */


    @DataProvider(name = "Credentials")
    public Object[][] getCredentials() {
        return new Object[][]{
                {"John", "John.123"},
                {"Mary", "Mary.987"},
                {"Tom", "Tom'+%&"},
                {"Ken", "Ken.Pass"}
        };
    }



    @Test(dataProvider = "Credentials")//Credentials data provider is in TestBase class. Since it is superclass of this class, we can use it.
    void dataProviderTest02(String username, String password) throws InterruptedException {
        System.out.println("Username: " + username + " || Password: " + password);
        driver.get("https://claruswaysda.github.io/signIn.html");
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password, Keys.ENTER);
        Thread.sleep(500);
        String alertText = driver.switchTo().alert().getText();
        Assert.assertEquals(alertText, "Incorrect username or password");

    }
}
