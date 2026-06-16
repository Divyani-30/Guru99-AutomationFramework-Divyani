package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class AccountPage {

    WebDriver driver;

    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }

    By newAccountLink = By.linkText("New Account");
    By customerId = By.name("cusid");
    By accountType = By.name("selaccount");
    By initialDeposit = By.name("inideposit");
    By submitBtn = By.name("button2");

    public void createAccount(String custId) {

        driver.findElement(newAccountLink).click();

        driver.findElement(customerId).sendKeys(custId);

        Select dropdown = new Select(driver.findElement(accountType));
        dropdown.selectByVisibleText("Savings");

        driver.findElement(initialDeposit).sendKeys("5000");

        driver.findElement(submitBtn).click();
    }
}