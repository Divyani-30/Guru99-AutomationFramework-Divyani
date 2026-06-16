package testcases;

import base.BaseTest;
import pages.CustomerPage;
import pages.LoginPage;
import utilities.ScreenshotUtil;
public class CustomerTest extends BaseTest {

    public static void main(String[] args) throws Exception {

        BaseTest base = new BaseTest();

        base.setup();

        LoginPage login = new LoginPage(driver);

        login.login("mngr663085", "depesyp");

        Thread.sleep(3000);

        CustomerPage customer = new CustomerPage(driver);

        customer.addCustomer();

        Thread.sleep(5000);

        System.out.println("Customer Created Successfully");
        ScreenshotUtil.capture(driver,"CustomerCreation");

        // base.tearDown();
    }
}