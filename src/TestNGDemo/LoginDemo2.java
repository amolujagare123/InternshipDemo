package TestNGDemo;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginDemo2 {

    WebDriver driver;

    @BeforeMethod // Method below this annotation will run before every test
    public void openBrowser()
    {
        driver = new ChromeDriver(); // opens browser
        driver.manage().window().maximize(); // maximizes window
    }

    @AfterMethod // Method below this annotation will run after every test
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(2000);
        driver.quit();
    }

    @Test
    public void loginTest1() {


        driver.get("https://stock.scriptinglogic.in/"); // opens url

        WebElement txtUsername = driver.findElement(By.xpath("//input[@id='login-username']")); // username is defined
        txtUsername.sendKeys("admin"); // username is entered

        WebElement txtPassword = driver.findElement(By.xpath("//input[@id='login-password']"));
        txtPassword.sendKeys("admin");

        WebElement btnLogin = driver.findElement(By.xpath("//input[@name='submit']"));
        btnLogin.click();


    }

    @Test
    public void loginTest2() {


        driver.get("https://stock.scriptinglogic.in/"); // opens url

        WebElement txtUsername = driver.findElement(By.xpath("//input[@id='login-username']")); // username is defined
        txtUsername.sendKeys("sdsdsd"); // username is entered

        WebElement txtPassword = driver.findElement(By.xpath("//input[@id='login-password']"));
        txtPassword.sendKeys("dsdsds");

        WebElement btnLogin = driver.findElement(By.xpath("//input[@name='submit']"));
        btnLogin.click();


    }

    @Test
    public void loginTest3() {


        driver.get("https://stock.scriptinglogic.in/"); // opens url

        WebElement txtUsername = driver.findElement(By.xpath("//input[@id='login-username']")); // username is defined
        txtUsername.sendKeys(" "); // username is entered

        WebElement txtPassword = driver.findElement(By.xpath("//input[@id='login-password']"));
        txtPassword.sendKeys(" ");

        WebElement btnLogin = driver.findElement(By.xpath("//input[@name='submit']"));
        btnLogin.click();


    }
}
