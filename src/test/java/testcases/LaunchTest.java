package testcases;

import base.BaseTest;

public class LaunchTest {

    public static void main(String[] args) throws InterruptedException {

        BaseTest base = new BaseTest();

        base.setup();

        System.out.println("Guru99 Application Opened Successfully");

        Thread.sleep(1000000); // wait 10 seconds

        base.tearDown();
    }
}