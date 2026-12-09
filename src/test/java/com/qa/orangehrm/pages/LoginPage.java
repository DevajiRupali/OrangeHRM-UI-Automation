package com.qa.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends OxdPage {

    private final By username = By.name("username");
    private final By password = By.name("password");
    private final By loginBtn = By.cssSelector("button[type='submit']");
    private final By alert    = By.cssSelector(".oxd-alert-content-text");
    private final By title    = By.cssSelector("h5.orangehrm-login-title");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public DashboardPage login(String user, String pass) {
        type(username, user);
        type(password, pass);
        click(loginBtn);
        return new DashboardPage(driver);
    }

    public boolean isLoaded() {
        return isDisplayed(title);
    }

    public String alertText() {
        return text(alert);
    }
}
