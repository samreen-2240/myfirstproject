package TestCases;
import org.testng.Assert;
import org.testng.annotations.Test;
import PageClasses.LoginPage;
import PageClasses.LogoutPage;
import TestBase.BaseTest;
public class logoutPageTest extends BaseTest {
    @Test
    public void verifyLogout() {
        LoginPage lp = new LoginPage(driver);
        lp.setUserName("Admin");
        lp.setPassword("admin123");
        lp.clickLogin();
        LogoutPage lo = new LogoutPage(driver);
        lo.logoutFromApp();
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("login"),"Logout failed");
    }
}