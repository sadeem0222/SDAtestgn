package test;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utilities.TestBase;

public class C12_DataProviderTask extends TestBase {
    /*
    Go to https://claruswaysda.github.io/Registration.html
    Fill the form
    Do it with all 3 ways
    (Same class Data Provider, Data Provider with Faker, Data Provider with Excel)
    */



    @Test(dataProvider = "form")
    void dataProviderTaskTest(String ssn, String firstName, String lastName)
    {
//        Go to https://claruswaysda.github.io/Registration.html
driver.get("https://claruswaysda.github.io/Registration.html");
//        Fill the form
// SSN
        driver.findElement(By.id("ssn")).sendKeys(ssn);

        // First Name
        driver.findElement(By.id("firstName")).sendKeys(firstName);

        // Last Name
        driver.findElement(By.id("lastName")).sendKeys(lastName);


//        Do it with all 3 ways
//        (Same class Data Provider, Data Provider with Faker, Data Provider with Excel)
    }
    @Test(dataProvider = "faker", dataProviderClass = utilities.DataProviderUtilities.class)
    void dataProviderTaskfaker(String ssn, String firstName, String lastName)
    {
//        Go to https://claruswaysda.github.io/Registration.html
        driver.get("https://claruswaysda.github.io/Registration.html");
//        Fill the form
// SSN
        driver.findElement(By.id("ssn")).sendKeys(ssn);

        // First Name
        driver.findElement(By.id("firstName")).sendKeys(firstName);

        // Last Name
        driver.findElement(By.id("lastName")).sendKeys(lastName);


//        Do it with all 3 ways
//        (Same class Data Provider, Data Provider with Faker, Data Provider with Excel)
    }

    @Test(dataProvider = "excelDP", dataProviderClass = utilities.DataProviderUtilities.class)
    void dataProviderTaskexel(String ssn, String firstName, String lastName)
    {
//        Go to https://claruswaysda.github.io/Registration.html
        driver.get("https://claruswaysda.github.io/Registration.html");
//        Fill the form
// SSN
        driver.findElement(By.id("ssn")).sendKeys(ssn);

        // First Name
        driver.findElement(By.id("firstName")).sendKeys(firstName);

        // Last Name
        driver.findElement(By.id("lastName")).sendKeys(lastName);


//        Do it with all 3 ways
//        (Same class Data Provider, Data Provider with Faker, Data Provider with Excel)
    }


    @DataProvider(name = "form")
    public Object[][] getFormData() {
        return new Object[][]{
                {"123-66-4567",  "John", "Doe"},
                {"654-66-9876",  "Tom", "Stark"},
                {"456-55-8799",  "Wayne", "Krank"}
        };
    }


}