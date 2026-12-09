package com.qa.orangehrm.tests;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.orangehrm.base.LoggedInTest;
import com.qa.orangehrm.pages.AddEmployeePage;
import com.qa.orangehrm.pages.EmployeeDetailsPage;
import com.qa.orangehrm.pages.EmployeeListPage;
import com.qa.orangehrm.utils.ExcelReader;

/**
 * PIM employee lifecycle on the shared demo: Add -> Search -> Delete -> Verify gone.
 * A unique Employee Id per run keeps tests independent of other people using the demo.
 */
public class EmployeeTest extends LoggedInTest {

    private String uniqueId() {
        return "QA" + String.valueOf(System.currentTimeMillis()).substring(5);
    }

    @Test(groups = {"smoke", "sanity", "regression"}, description = "Add an employee and open the profile")
    public void addEmployee() {
        Map<String, String> d = ExcelReader.read("Employee").get(0);
        EmployeeDetailsPage details = new AddEmployeePage(driver).open()
                .addEmployee(d.get("FirstName"), d.get("MiddleName"), d.get("LastName"), uniqueId());

        Assert.assertTrue(details.isLoaded(), "Profile page not opened after save");
        Assert.assertTrue(details.fullName().contains(d.get("FirstName")), "Profile name mismatch");
    }

    @Test(groups = {"sanity", "regression"}, description = "Added employee can be found by Employee Id, then deleted")
    public void addSearchDeleteEmployee() {
        Map<String, String> d = ExcelReader.read("Employee").get(0);
        String id = uniqueId();
        Assert.assertTrue(new AddEmployeePage(driver).open()
                .addEmployee(d.get("FirstName"), d.get("MiddleName"), d.get("LastName"), id).isLoaded());

        EmployeeListPage list = new EmployeeListPage(driver).open();
        list.searchById(id);
        Assert.assertEquals(list.rowCount(), 1, "Employee not found by id " + id);
        Assert.assertEquals(list.firstRowCell(2), id);
        Assert.assertTrue(list.firstRowCell(3).startsWith(d.get("FirstName")));
        Assert.assertEquals(list.firstRowCell(4), d.get("LastName"));

        list.deleteFirstRow();
        Assert.assertEquals(list.toast(), "Successfully Deleted");

        list.open().searchById(id);
        Assert.assertTrue(list.noRecordsShown(), "Employee still listed after delete");
    }

    @Test(groups = {"regression"}, description = "First and last name are required")
    public void requiredFields() {
        AddEmployeePage page = new AddEmployeePage(driver).open();
        page.saveEmpty();
        Assert.assertEquals(page.requiredErrors(), 2, "Expected 'Required' under First and Last Name");
    }

    @Test(groups = {"regression"}, description = "Search with an unknown id shows 'No Records Found'")
    public void searchUnknownEmployee() {
        EmployeeListPage list = new EmployeeListPage(driver).open();
        list.searchById("NOPE" + System.nanoTime() % 100000);
        Assert.assertTrue(list.noRecordsShown());
    }
}
