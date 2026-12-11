package com.qa.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.qa.orangehrm.utils.ConfigReader;

/**
 * Helpers for OrangeHRM's "OXD" component library: label-based inputs, loaders,
 * toasts, table rows and the delete-confirmation dialog.
 */
public abstract class OxdPage extends BasePage {

    protected final By loader       = By.cssSelector(".oxd-form-loader, .oxd-loading-spinner");
    protected final By toastMessage = By.cssSelector(".oxd-toast .oxd-text--toast-message");
    protected final By tableRows    = By.cssSelector(".oxd-table-body .oxd-table-card");
    protected final By noRecords    = By.xpath("//span[normalize-space()='No Records Found']");
    protected final By submitButton = By.cssSelector("button[type='submit']");
    protected final By requiredMsg  = By.cssSelector("span.oxd-input-field-error-message");
    protected final By confirmDelete = By.cssSelector(".oxd-dialog-sheet button.oxd-button--label-danger");
    protected final By breadcrumb   = By.cssSelector("h6.oxd-topbar-header-breadcrumb-module");

    protected OxdPage(WebDriver driver) {
        super(driver);
    }

    /** Input that sits under a visible label, e.g. labelInput("Employee Id"). */
    protected By labelInput(String label) {
        // <div class="oxd-input-group"> <div class="..label-wrapper"><label>X</label></div> <div><input/></div> </div>
        return By.xpath("//label[normalize-space()='" + label + "']/parent::div/following-sibling::div//input");
    }

    protected void waitForLoader() {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
        } catch (Exception ignored) {
            // loader may never appear for fast responses
        }
    }

    protected void open(String path) {
        driver.get(ConfigReader.get("appRoot") + path);
        waitForLoader();
    }

    public String toast() {
        return text(toastMessage);
    }

    public String module() {
        return text(breadcrumb);
    }

    public int rowCount() {
        waitForLoader();
        return driver.findElements(tableRows).size();
    }

    public boolean noRecordsShown() {
        return isDisplayed(noRecords);
    }

    /** Waits for the validation text to render before counting (findElements alone does not wait). */
    public int requiredErrors() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(requiredMsg));
        } catch (org.openqa.selenium.TimeoutException e) {
            return 0;
        }
        return driver.findElements(requiredMsg).size();
    }
}
