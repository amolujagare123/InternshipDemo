package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://[::1]/ip2/index.php/sessions/login");

        WebElement txtUsername = driver.findElement(By.id("email"));
        txtUsername.sendKeys("amolujagare@gmail.com");

        WebElement txtPassword = driver.findElement(By.id("password"));
        txtPassword.sendKeys("admin123");

        WebElement btnLogin = driver.findElement(By.tagName("button"));
        btnLogin.click();


        driver.findElement(By.xpath("//*[@id=\"ip-navbar-collapse\"]/ul[1]/li[2]/a")).click();

        driver.findElement(By.linkText("Add Client")).click();

        driver.findElement(By.id("client_name")).sendKeys("Aniket");
        driver.findElement(By.id("client_surname")).sendKeys("Deshpande");
        driver.findElement(By.id("client_phone")).sendKeys("7878788");
        driver.findElement(By.id("client_email")).sendKeys("7878788");

        driver.findElement(By.id("btn-submit")).click();
    }
}
