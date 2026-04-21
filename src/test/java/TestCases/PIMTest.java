package TestCases;
import org.testng.Assert;
import org.testng.annotations.Test;
import PageClasses.LoginPage;
import PageClasses.PimPage;
import TestBase.BaseTest;

public class PIMTest extends BaseTest {

    @Test
    public void verifyPIMPage() {

        LoginPage lp = new LoginPage(driver);
        lp.setUserName("Admin");
        lp.setPassword("admin123");
        lp.clickLogin();
        PimPage pim = new PimPage(driver);
        pim.clickPIMMenu();
        boolean status = pim.isPIMPageDisplayed();
        Assert.assertTrue(status, "PIM page not displayed!");
    }
}