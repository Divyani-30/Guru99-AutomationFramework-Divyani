package testcases;

import base.BaseTest;
import pages.LoginPage;
import pages.TransactionPage;
import utilities.ScreenshotUtil;

public class DepositTest extends BaseTest {

    public static void main(String[] args) throws Exception {

        BaseTest base = new BaseTest();

        base.setup();

        LoginPage login = new LoginPage(driver);

        login.login("mngr663085", "depesyp");

        Thread.sleep(3000);

        TransactionPage transaction = new TransactionPage(driver);

        transaction.depositAmount("184665");

        Thread.sleep(5000);

        System.out.println("Deposit Successful");
        ScreenshotUtil.capture(driver,"DepositSuccessfull");

        // base.tearDown();
    }
}