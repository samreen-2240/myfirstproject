package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageClasses.LoginPage;
import TestBase.BaseTest;

public class LoginPageTest extends BaseTest {

    @Test
    public void testLogin() throws InterruptedException {

        LoginPage lp = new LoginPage(driver);

        lp.setUserName("Admin");
        lp.setPassword("admin123");
        lp.clickLogin();

        Thread.sleep(3000);

        String title = driver.getTitle();
        Assert.assertTrue(title.contains("OrangeHRM"), "Login Failed!");
    }
}