package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TransactionPage {

    WebDriver driver;

    public TransactionPage(WebDriver driver) {
        this.driver = driver;
    }

    By depositLink = By.linkText("Deposit");
    By accountNo = By.name("accountno");
    By amount = By.name("ammount");
    By description = By.name("desc");
    By submitBtn = By.name("AccSubmit");

    public void depositAmount(String accId) {

        driver.findElement(depositLink).click();

        driver.findElement(accountNo).sendKeys(accId);

        driver.findElement(amount).sendKeys("2000");

        driver.findElement(description).sendKeys("Initial Deposit");

        driver.findElement(submitBtn).click();
    }
}