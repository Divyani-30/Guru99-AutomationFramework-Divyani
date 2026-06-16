package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    By userId = By.name("uid");
    By password = By.name("password");
    By loginBtn = By.name("btnLogin");

    public void login(String uid, String pwd) {
        driver.findElement(userId).sendKeys(uid);
        driver.findElement(password).sendKeys(pwd);
        driver.findElement(loginBtn).click();
    }
}