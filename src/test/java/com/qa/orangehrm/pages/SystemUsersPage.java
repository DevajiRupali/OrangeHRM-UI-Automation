package com.qa.orangehrm.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** Admin > User Management > Users (/admin/viewSystemUsers). */
public class SystemUsersPage extends OxdPage {

    /** First input in the filter card is "Username". */
    private final By usernameFilter = By.cssSelector(".oxd-table-filter input.oxd-input");
    /** On small screens the "System Users" filter card starts collapsed - this arrow expands it. */
    /** The ▼ caret next to the "System Users" title - expands the collapsed filter card. */
    private final By filterToggle   = By.cssSelector(".oxd-table-filter-header .bi-caret-down-fill, .oxd-table-filter-header .bi-caret-up-fill");

    public SystemUsersPage(WebDriver driver) {
        super(driver);
    }

    public SystemUsersPage open() {
        open("/admin/viewSystemUsers");
        wait.until(d -> !d.findElements(tableRows).isEmpty() || !d.findElements(noRecords).isEmpty());
        return this;
    }

    /** Open the filter card if the app shows it collapsed (demo default / small screens). */
    private void expandFilter() {
        if (driver.findElements(usernameFilter).stream().noneMatch(org.openqa.selenium.WebElement::isDisplayed)) {
            org.openqa.selenium.WebElement caret = visible(filterToggle);
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "arguments[0].closest('button') ? arguments[0].closest('button').click() : arguments[0].click();", caret);
        }
        visible(usernameFilter);
    }

    public void searchByUsername(String username) {
        expandFilter();
        type(usernameFilter, username);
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
