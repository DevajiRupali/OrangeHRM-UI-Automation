package com.qa.orangehrm.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.orangehrm.base.LoggedInTest;
import com.qa.orangehrm.pages.SystemUsersPage;
import com.qa.orangehrm.utils.ConfigReader;

public class AdminUsersTest extends LoggedInTest {

    @Test(groups = {"smoke", "sanity", "regression"}, description = "System users list loads")
    public void usersListLoads() {
        SystemUsersPage users = new SystemUsersPage(driver).open();
        Assert.assertEquals(users.module(), "Admin");
        Assert.assertTrue(users.rowCount() > 0, "No system users listed");
    }

    @Test(groups = {"sanity", "regression"}, description = "Search finds the Admin user with Admin role")
    public void searchAdminUser() {
        SystemUsersPage users = new SystemUsersPage(driver).open();
        users.searchByUsername(ConfigReader.get("username"));
        List<String> names = users.usernames();
        Assert.assertTrue(names.contains(ConfigReader.get("username")), "Admin not found: " + names);
        Assert.assertTrue(users.roles().contains("Admin"));
    }

    @Test(groups = {"regression"}, description = "Search for a non-existent user shows no records")
    public void searchUnknownUser() {
        SystemUsersPage users = new SystemUsersPage(driver).open();
        users.searchByUsername("no_such_user_" + System.nanoTime() % 100000);
        Assert.assertTrue(users.noRecordsShown());
    }
}
