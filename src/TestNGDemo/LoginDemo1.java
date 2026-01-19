package TestNGDemo;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginDemo1 {

    @Test
    public void loginTest1() {

        WebDriver driver = new ChromeDriver(); // opens browser
        driver.manage().window().maximize(); // maximizes window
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

        WebDriver driver = new ChromeDriver(); // opens browser
        driver.manage().window().maximize(); // maximizes window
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

        WebDriver driver = new ChromeDriver(); // opens browser
        driver.manage().window().maximize(); // maximizes window
        driver.get("https://stock.scriptinglogic.in/"); // opens url

        WebElement txtUsername = driver.findElement(By.xpath("//input[@id='login-username']")); // username is defined
        txtUsername.sendKeys(""); // username is entered

        WebElement txtPassword = driver.findElement(By.xpath("//input[@id='login-password']"));
        txtPassword.sendKeys("");

        WebElement btnLogin = driver.findElement(By.xpath("//input[@name='submit']"));
        btnLogin.click();


    }
}
