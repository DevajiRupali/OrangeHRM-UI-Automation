package com.qa.orangehrm.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** Admin > User Management > Users (/admin/viewSystemUsers). */
public class SystemUsersPage extends OxdPage {

    public SystemUsersPage(WebDriver driver) {
        super(driver);
    }

    public SystemUsersPage open() {
        open("/admin/viewSystemUsers");
        visible(labelInput("Username"));
        return this;
    }

    public void searchByUsername(String username) {
        type(labelInput("Username"), username);
        click(submitButton);
        waitForLoader();
    }

    /** Usernames in the results (column 2). */
    public List<String> usernames() {
        List<String> out = new ArrayList<>();
        if (rowCount() == 0) return out;
        for (WebElement row : allVisible(tableRows)) {
            out.add(row.findElements(By.cssSelector(".oxd-table-cell")).get(1).getText().trim());
        }
        return out;
    }

    /** Roles in the results (column 3). */
    public List<String> roles() {
        List<String> out = new ArrayList<>();
        if (rowCount() == 0) return out;
        for (WebElement row : allVisible(tableRows)) {
            out.add(row.findElements(By.cssSelector(".oxd-table-cell")).get(2).getText().trim());
        }
        return out;
    }
}
