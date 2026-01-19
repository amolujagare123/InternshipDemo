package TestNGDemo.real;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SocialMediaTest {

    WebDriver driver;

    @BeforeClass
    public void launchBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void facebook() {
        driver.get("https://www.facebook.com");
        System.out.println("Facebook launched");
    }

    @Test
    public void instagram() {
        driver.get("https://www.instagram.com");
        System.out.println("Instagram launched");
    }

    @Test
    public void linkedin() {
        driver.get("https://www.linkedin.com");
        System.out.println("LinkedIn launched");
    }

    @AfterClass
    public void closeBrowser() throws InterruptedException {

       Thread.sleep(2000);
        if (driver != null) {
            driver.quit();
        }
        System.out.println("Browser closed");
    }
}