package test;

import org.testng.annotations.*;

public class C01_anotation {

    @BeforeSuite
    void besfore(){
        System.out.println("BeforeSuite");
    }
    @BeforeTest
    void besforetest(){
        System.out.println("BeforeTest");

    }
    @BeforeClass
    void beforeclass(){
        System.out.println("BeforeClass");

    }
    @BeforeMethod
    void beforemethod(){
        System.out.println("BeforeMethod");

    }
    @Test
    void test(){
        System.out.println("Test");

    }
    @AfterMethod
    void aftesrmethod(){
        System.out.println("AfterMethod");

    }
    @AfterClass
    void afterclass(){
        System.out.println("AfterClass");

    }
    @AfterTest
    void afertest(){
        System.out.println("AfterTest");

    }

    @AfterSuite
    void aftesr(){
        System.out.println("AfterSuite");

    }
}
