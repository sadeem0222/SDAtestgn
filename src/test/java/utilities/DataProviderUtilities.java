package utilities;
import com.github.javafaker.Faker;
import org.testng.annotations.DataProvider;

public class DataProviderUtilities {




    @DataProvider(name = "faker")
    public Object[][] getFakeRecords() {
        Faker faker = new Faker();
        return new Object[][]{
                {faker.idNumber().ssnValid(),faker.name().firstName(),faker.name().lastName()},
                {faker.idNumber().ssnValid(),faker.name().firstName(),faker.name().lastName()},
                {faker.idNumber().ssnValid(),faker.name().firstName(),faker.name().lastName()},
                {faker.idNumber().ssnValid(),faker.name().firstName(),faker.name().lastName()}




        };
    }


    @DataProvider(name = "excelDP")
    public Object[][] getUserDataFromExcel() {
        ExcelUtilities eu = new ExcelUtilities("src/main/resources/Users.xlsx", "UserData");
        return eu.getExcelDataAsArray();
    }







}