import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;


public class POM_firstPage {

    //All objects of this class will use the SAME driver
    WebDriver driver;

    //The constructor receives the WebDriver instance from the test class and assigns it to the page object so that all web elements in that class can use the same browser instance.
    public POM_firstPage(WebDriver driver) {
        this.driver = driver;
    }

    //xpath of parent window and child window
    private By parentWindowLinkedIn = By.xpath("//a[contains(@href,'linkedin.com/company/orangehrm')]");
    private By modal = By.xpath("//div[@class='modal__main w-full']/div");
    private String parentWindow;
    private By parentWindowFacebook = By.xpath("//a[contains(@href,'facebook.com/OrangeHRM')]");

    public void takeScreenshot() throws IOException {
        File scr = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(scr, new File("C:\\Users\\MANURAJ\\workspace\\ProjectOnSelenium\\src\\test\\java\\filename1.jpg"));
    }


    //===== Switching from parent to child window and also switch to specific window and back to Parent =====
    public void clickLinkedin() {
        parentWindow = driver.getWindowHandle();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(parentWindowLinkedIn));
        driver.findElement(parentWindowLinkedIn).click();
    }

    public void switchParentToLinkedinChild(WebDriver driver) {
        Set<String> whs = driver.getWindowHandles();
        List<String> windowHandleList = new ArrayList<>(whs);
        for (String e : windowHandleList) {
            driver.switchTo().window(e);
            String title = driver.getTitle();
            if (title.equals("OrangeHRM | LinkedIn")) {
                System.out.println("Switched to child window");
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.visibilityOfElementLocated(modal));
                String modalText = driver.findElement(modal).getText();
                System.out.println("Modal Text: " + modalText);
                break;
            }
        }
        driver.switchTo().window(String.valueOf(parentWindow));

    }


}




