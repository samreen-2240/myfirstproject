package PageClasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PimPage {
    WebDriver driver;
    public PimPage(WebDriver driver) {
        this.driver = driver;
    }
    By pimMenu = By.xpath("//span[text()='PIM']");
    By pimHeader = By.xpath("//h6[text()='PIM']");
 
    public void clickPIMMenu() {
        driver.findElement(pimMenu).click();
    }

    public boolean isPIMPageDisplayed() {
        return driver.findElement(pimHeader).isDisplayed();
    }
}
