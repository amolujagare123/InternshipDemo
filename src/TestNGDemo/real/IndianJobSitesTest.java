package TestNGDemo.real;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class IndianJobSitesTest {

    WebDriver driver;

    @BeforeClass
    public void launchBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void naukri() {
        driver.get("https://www.naukri.com");
        System.out.println("Naukri launched");
    }

    @Test
    public void indeed() {
        driver.get("https://www.indeed.com");
        System.out.println("Indeed launched");
    }

    @Test
    public void monster() {
        driver.get("https://www.monsterindia.com");
        System.out.println("Monster launched");
    }

    @AfterClass
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
        System.out.println("Browser closed");
    }
}
