package testcases;

import base.BaseTest;
import pages.LoginPage;


public class LoginTest extends BaseTest {

    public static void main(String[] args) throws InterruptedException {

        BaseTest base = new BaseTest();

        base.setup();

        LoginPage login = new LoginPage(driver);

        login.login("mngr663085", "depesyp");

        Thread.sleep(500000);

        System.out.println("Login Successful");
        

        // base.tearDown();
    }
}