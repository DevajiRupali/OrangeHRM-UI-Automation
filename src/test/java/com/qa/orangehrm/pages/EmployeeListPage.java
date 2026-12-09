package com.qa.orangehrm.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** PIM > Employee List (/pim/viewEmployeeList). */
public class EmployeeListPage extends OxdPage {

    private final By resetBtn = By.xpath("//button[normalize-space()='Reset']");

    public EmployeeListPage(WebDriver driver) {
        super(driver);
    }

    public EmployeeListPage open() {
        open("/pim/viewEmployeeList");
        visible(labelInput("Employee Id"));
        return this;
    }

    public void searchById(String employeeId) {
        type(labelInput("Employee Id"), employeeId);
        click(submitButton);
        waitForLoader();
    }

    public void reset() {
        click(resetBtn);
        waitForLoader();
    }

    /** Text of a cell (1-based column) in the first result row. Column 2 = Id, 3 = First (& Middle) Name, 4 = Last Name. */
    public String firstRowCell(int column) {
        List<WebElement> cells = allVisible(tableRows).get(0).findElements(By.cssSelector(".oxd-table-cell"));
        return cells.get(column - 1).getText().trim();
    }

    public void deleteFirstRow() {
        WebElement row = allVisible(tableRows).get(0);
        row.findElement(By.cssSelector("i.bi-trash")).click();
        click(confirmDelete);
        waitForLoader();
    }
}
