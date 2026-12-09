package com.qa.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** PIM > employee record (/pim/viewPersonalDetails/empNumber/N). */
public class EmployeeDetailsPage extends OxdPage {

    private final By fullName = By.cssSelector(".orangehrm-edit-employee-name h6");

    public EmployeeDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        try {
            waitForUrl("/pim/viewPersonalDetails/empNumber/");
            waitForLoader();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /** The header is filled in by an API call after the page opens - wait until it has text. */
    public String fullName() {
        wait.until(d -> {
            String t = d.findElement(fullName).getText().trim();
            return !t.isEmpty() ? t : null;
        });
        return text(fullName);
    }
}
