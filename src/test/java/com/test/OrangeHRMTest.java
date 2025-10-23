package com.test;

import com.pages.*;
import com.utils.ConfigReader;
import com.utils.TestBase;
import org.testng.annotations.Test;

public class OrangeHRMTest extends TestBase {
    @Test
    public void testCreateAdminUser() {
        String username = ConfigReader.readPropertyFileData("userName", "config");
        String password = ConfigReader.readPropertyFileData("password", "config");
        String empName = ConfigReader.readPropertyFileData("empName", "config");
        String newUserName = ConfigReader.readPropertyFileData("newUserName", "config");
        String newUserPassword = ConfigReader.readPropertyFileData("newUserPassword", "config");
        String newUserConfirmPassword = ConfigReader.readPropertyFileData("newUserConfirmPassword", "config");

        LoginPage loginPage = new LoginPage(page);
        loginPage.login(username, password);
        page.waitForSelector("text=Dashboard");

        AdminPage adminPage = new AdminPage(page);
        adminPage.openAdminSection();
        adminPage.clickAddButton();
        adminPage.fillUserDetails(empName, newUserName, newUserPassword, newUserConfirmPassword);
        adminPage.saveUser();
        page.waitForSelector("text=Successfully Saved");

        SearchPage searchUserPage = new SearchPage(page);
        String searchRole = ConfigReader.readPropertyFileData("searchRole", "config");
        String searchStatus = ConfigReader.readPropertyFileData("searchStatus", "config");
        searchUserPage.searchUser(newUserName, searchRole, searchStatus);

        EditPage editUserPage = new EditPage(page);
        String newStatus = ConfigReader.readPropertyFileData("newStatus", "config");
        editUserPage.editUserStatus(newUserName, newStatus);

        DeletePage deleteUserPage = new DeletePage(page);
        deleteUserPage.deleteUser();
    }
}