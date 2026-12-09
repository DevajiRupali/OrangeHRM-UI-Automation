package com.qa.orangehrm.base;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;

import com.qa.orangehrm.pages.DashboardPage;
import com.qa.orangehrm.pages.LoginPage;
import com.qa.orangehrm.utils.ConfigReader;

/** Logs in as Admin before every test. */
public abstract class LoggedInTest extends BaseTest {

    protected DashboardPage dashboard;

    @BeforeMethod(alwaysRun = true)
    public void loginAsAdmin() {
        dashboard = new LoginPage(driver).login(ConfigReader.get("username"), ConfigReader.get("password"));
        Assert.assertTrue(dashboard.isLoaded(), "Admin login failed");
    }
}
