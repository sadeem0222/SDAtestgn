package test;

import org.testng.annotations.Test;

public class C04_TestNGAnnotationAttributesPractice {

// 2. Create 5 test methods with different priorities (1, 3, 2, 5, 4)
// 3. Create one test method with
//            enabled = false
// 4. Create a test method with timeout of 3 seconds that includes
//Thread.sleep(2000)
//        5. Create a test method with timeout of 1 second that includes
//Thread.sleep(2000) (should fail)
//            6. Add meaningful descriptions to all test methods
// 7. Create test methods with groups: "smoke", "regression", "api"


    @Test(priority=1, enabled = false,description = "test1",groups = "smoke")
    void test1(){
        System.out.println("test 1");
    }
    @Test(priority=3,timeOut = 3000,description = "test2", groups = "smoke")
    void test2() throws InterruptedException {
        Thread.sleep(2000);
        System.out.println("test 2");

    }
    @Test(priority=2,timeOut = 1000,description = "test3", groups = "regression")
    void test3() throws InterruptedException {
        Thread.sleep(2000);
        System.out.println("test 3");

    }
    @Test(priority=5,description = "test4", groups = "regression")
    void test4(){
        System.out.println("test 4");

    }
    @Test(priority=4,description = "test5", groups = "api")
    void test5(){
        System.out.println("test 5");

    }
}
