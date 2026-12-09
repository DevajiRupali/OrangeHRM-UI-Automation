package com.qa.orangehrm.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** Dashboard + left menu + user dropdown (available on every page after login). */
public class DashboardPage extends OxdPage {

    private final By widgets   = By.cssSelector(".orangehrm-dashboard-widget");
    private final By menuNames = By.cssSelector(".oxd-main-menu-item--name");
    private final By userMenu  = By.cssSelector(".oxd-userdropdown-tab");
    private final By userName  = By.cssSelector(".oxd-userdropdown-name");
    private final By logout    = By.xpath("//a[normalize-space()='Logout']");
    private final By menuSearch = By.cssSelector(".oxd-main-menu-search input");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        try {
            waitForUrl("/dashboard");
            return module().equals("Dashboard");
        } catch (Exception e) {
            return false;
        }
    }

    public int widgetCount() {
        return allVisible(widgets).size();
    }

    public List<String> menuItems() {
        List<String> out = new ArrayList<>();
        for (WebElement e : allVisible(menuNames)) out.add(e.getText().trim());
        return out;
    }

    public void openMenu(String item) {
        click(By.xpath("//span[contains(@class,'oxd-main-menu-item--name') and normalize-space()='" + item + "']"));
        waitForLoader();
    }

    public void searchMenu(String text) {
        type(menuSearch, text);
    }

    public String loggedInUser() {
        return text(userName);
    }

    public LoginPage logout() {
        click(userMenu);
        click(logout);
        return new LoginPage(driver);
    }
}
