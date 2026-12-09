package com.qa.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** PIM > Add Employee (/pim/addEmployee). */
public class AddEmployeePage extends OxdPage {

    private final By firstName  = By.name("firstName");
    private final By middleName = By.name("middleName");
    private final By lastName   = By.name("lastName");

    public AddEmployeePage(WebDriver driver) {
        super(driver);
    }

    public AddEmployeePage open() {
        open("/pim/addEmployee");
        visible(firstName);
        return this;
    }

    public EmployeeDetailsPage addEmployee(String first, String middle, String last, String employeeId) {
        if (!first.isEmpty()) type(firstName, first);
        if (!middle.isEmpty()) type(middleName, middle);
        if (!last.isEmpty()) type(lastName, last);
        if (employeeId != null) {
            By id = labelInput("Employee Id");
            visible(id).sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"),
                    org.openqa.selenium.Keys.DELETE);
            type(id, employeeId);
        }
        click(submitButton);
        return new EmployeeDetailsPage(driver);
    }

    public void saveEmpty() {
        click(submitButton);
    }
}
