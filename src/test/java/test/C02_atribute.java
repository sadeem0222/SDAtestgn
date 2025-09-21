package test;

import org.testng.annotations.Test;

public class C02_atribute {
    @Test(priority=1)
    void test1(){
        System.out.println("Test1");

    } @Test(priority=4)
    void test2(){
        System.out.println("Test2");

    } @Test(priority=3)
    void test3(){
        System.out.println("Test3");

    }
    @Test(priority=2)
    void test4(){
        System.out.println("Test4");

    }
    @Test(priority=5)
    void test5(){
        System.out.println("Test5");

    }
    @Test(priority=6)
    void test6(){
        System.out.println("Test6");

    }
}
