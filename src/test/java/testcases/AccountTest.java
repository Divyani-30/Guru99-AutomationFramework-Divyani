package testcases;

import base.BaseTest;
import pages.AccountPage;
import pages.LoginPage;
import utilities.ScreenshotUtil;

public class AccountTest extends BaseTest {

    public static void main(String[] args) throws Exception {

        BaseTest base = new BaseTest();

        base.setup();

        LoginPage login = new LoginPage(driver);

        login.login("mngr663085", "depesyp");

        Thread.sleep(3000);

        AccountPage account = new AccountPage(driver);

        account.createAccount("4342");

        Thread.sleep(5000);

        System.out.println("Account Created Successfully");
        ScreenshotUtil.capture(driver,"NewAccountCreation");

        // base.tearDown();
    }
}