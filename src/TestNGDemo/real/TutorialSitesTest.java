package TestNGDemo.real;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TutorialSitesTest {

    WebDriver driver;

    @BeforeClass
    public void launchBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void w3schools() {
        driver.get("https://www.w3schools.com");
        System.out.println("W3Schools launched");
    }

    @Test
    public void javatpoint() {
        driver.get("https://www.javatpoint.com");
        System.out.println("JavaTpoint launched");
    }

    @Test
    public void tutorialspoint() {
        driver.get("https://www.tutorialspoint.com");
        System.out.println("TutorialsPoint launched");
    }

    @AfterClass
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
        System.out.println("Browser closed");
    }
}
