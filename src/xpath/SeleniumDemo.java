package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver(); // opens browser
        driver.manage().window().maximize(); // maximizes window
        driver.get("https://stock.scriptinglogic.in/"); // opens url

        WebElement txtUsername = driver.findElement(By.xpath("//input[@id='login-username']")); // username is defined
        txtUsername.sendKeys("admin"); // username is entered

        WebElement txtPassword = driver.findElement(By.xpath("//input[@id='login-password']"));
        txtPassword.sendKeys("admin");

        WebElement btnLogin = driver.findElement(By.xpath("//input[@name='submit']"));
        btnLogin.click();


        driver.findElement(By.linkText("Add Customer")).click();

        driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Mahesh");
        driver.findElement(By.xpath("//textarea[@name='address']")).sendKeys("savedi, Ahilyanagar");
        driver.findElement(By.xpath("//input[@name='contact1']")).sendKeys("4434343");
        driver.findElement(By.xpath("//input[@name='contact2']")).sendKeys("43443434");
        driver.findElement(By.xpath("//input[@name='Submit']")).click();



    }
}
