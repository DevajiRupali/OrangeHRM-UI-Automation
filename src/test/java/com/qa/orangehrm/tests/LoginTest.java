package com.qa.orangehrm.tests;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.orangehrm.base.BaseTest;
import com.qa.orangehrm.pages.DashboardPage;
import com.qa.orangehrm.pages.LoginPage;
import com.qa.orangehrm.utils.ConfigReader;
import com.qa.orangehrm.utils.ExcelReader;

public class LoginTest extends BaseTest {

    @Test(groups = {"smoke", "sanity", "regression"}, description = "Admin logs in and sees the Dashboard")
    public void validLogin() {
        DashboardPage d = new LoginPage(driver).login(ConfigReader.get("username"), ConfigReader.get("password"));
        Assert.assertTrue(d.isLoaded(), "Dashboard not shown");
    }

    @DataProvider(name = "invalidLogins")
    public Object[][] invalidLogins() {
        return ExcelReader.provider("InvalidLogin");
    }

    @Test(dataProvider = "invalidLogins", groups = {"regression"}, description = "Invalid / blank credentials (Excel)")
    public void invalidLogin(Map<String, String> d) {
        LoginPage login = new LoginPage(driver);
        login.login(d.get("Username"), d.get("Password"));
        if (d.get("Expected").equals("Required")) {
            Assert.assertTrue(login.requiredErrors() > 0, d.get("TestCase") + ": 'Required' message expected");
        } else {
            Assert.assertEquals(login.alertText(), d.get("Expected"), d.get("TestCase"));
        }
        Assert.assertTrue(login.isLoaded(), d.get("TestCase") + ": should stay on login page");
    }

    @Test(groups = {"smoke", "sanity", "regression"}, description = "Logout ends the session")
    public void logout() {
        DashboardPage d = new LoginPage(driver).login(ConfigReader.get("username"), ConfigReader.get("password"));
        LoginPage login = d.logout();
        Assert.assertTrue(login.isLoaded(), "Login page not shown after logout");

        driver.get(ConfigReader.get("appRoot") + "/dashboard/index");
        Assert.assertTrue(new LoginPage(driver).isLoaded(), "Dashboard opened after logout");
    }
}
