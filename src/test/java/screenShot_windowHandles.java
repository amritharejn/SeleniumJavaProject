import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.formula.functions.T;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;

public class screenShot_windowHandles {

    static WebDriver driver;

    public static void main(String args[]) throws IOException {
//      System.setProperty("webdriver.chrome.driver" , "C:\\Users\\MANURAJ\\eclipse-workspace\\chromedriver_win32\\chromedriver.exe");
//      WebDriver driver = new ChromeDriver();
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        POM_firstPage pf = new POM_firstPage(driver);

        //screenshot
        pf.takeScreenshot();

       //window Handles
        pf.clickLinkedin();
        pf.switchParentToLinkedinChild(driver);




    }




}
