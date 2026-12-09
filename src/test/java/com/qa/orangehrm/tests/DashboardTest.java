package com.qa.orangehrm.tests;

import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.orangehrm.base.LoggedInTest;
import com.qa.orangehrm.utils.ExcelReader;

public class DashboardTest extends LoggedInTest {

    @Test(groups = {"smoke", "sanity", "regression"}, description = "Dashboard widgets and user name are shown")
    public void dashboardWidgets() {
        Assert.assertTrue(dashboard.widgetCount() >= 5, "Expected at least 5 dashboard widgets");
        Assert.assertFalse(dashboard.loggedInUser().isEmpty(), "Logged-in user name missing");
    }

    @Test(groups = {"regression"}, description = "Admin sees all main menu items")
    public void menuItemsForAdmin() {
        List<String> items = dashboard.menuItems();
        for (String m : new String[] {"Admin", "PIM", "Leave", "Time", "Recruitment", "My Info", "Performance", "Dashboard", "Directory"}) {
            Assert.assertTrue(items.contains(m), "Menu item missing: " + m);
        }
    }

    @DataProvider(name = "modules")
    public Object[][] modules() {
        return ExcelReader.provider("MenuNavigation");
    }

    @Test(dataProvider = "modules", groups = {"sanity", "regression"}, description = "Each menu item opens its module (Excel)")
    public void navigateToModule(Map<String, String> d) {
        dashboard.openMenu(d.get("MenuItem"));
        Assert.assertTrue(dashboard.currentUrl().contains(d.get("UrlContains")),
                d.get("TestCase") + ": URL " + dashboard.currentUrl());
        Assert.assertEquals(dashboard.module(), d.get("Header"), d.get("TestCase"));
    }

    @Test(groups = {"regression"}, description = "Menu search filters the menu")
    public void menuSearch() {
        dashboard.searchMenu("PIM");
        List<String> items = dashboard.menuItems();
        Assert.assertEquals(items, List.of("PIM"), "Search should leave only PIM");
    }
}
