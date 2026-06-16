
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CustomerPage {

    WebDriver driver;

    public CustomerPage(WebDriver driver) {
        this.driver = driver;
    }

    By newCustomerLink = By.linkText("New Customer");
    By customerName = By.name("name");
    By femaleGender = By.xpath("//input[@value='f']");
    By dob = By.name("dob");
    By address = By.name("addr");
    By city = By.name("city");
    By state = By.name("state");
    By pin = By.name("pinno");
    By mobile = By.name("telephoneno");
    By email = By.name("emailid");
    By password = By.name("password");
    By submitBtn = By.name("sub");

    public void addCustomer() {

        driver.findElement(newCustomerLink).click();

        driver.findElement(customerName).sendKeys("Divyani");

        driver.findElement(femaleGender).click();

        driver.findElement(dob).sendKeys("30-03-2003");

        driver.findElement(address).sendKeys("Nagpur Maharashtra");

        driver.findElement(city).sendKeys("Nagpur");

        driver.findElement(state).sendKeys("Maharashtra");

        driver.findElement(pin).sendKeys("440001");

        driver.findElement(mobile).sendKeys("9145754461");

        driver.findElement(email)
              .sendKeys("divyani" + System.currentTimeMillis() + "@gmail.com");

        driver.findElement(password).sendKeys("Test123");

        driver.findElement(submitBtn).click();
    }
}