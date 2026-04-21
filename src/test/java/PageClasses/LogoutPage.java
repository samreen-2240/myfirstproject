package PageClasses;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class LogoutPage {
    WebDriver driver;
    public LogoutPage(WebDriver driver) {
        this.driver = driver;
    }
    By userDropdown = By.xpath("//span[@class='oxd-userdropdown-tab']");
    By logoutBtn = By.xpath("//a[text()='Logout']");
    public void clickUserDropdown() {
        driver.findElement(userDropdown).click();
    }
    public void clickLogout() {
        driver.findElement(logoutBtn).click();
    }
    public void logoutFromApp() {
        clickUserDropdown();
        clickLogout();
    }
}