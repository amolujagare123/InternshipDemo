package basic;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class alertDemo {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://amolujagare.com/alerts-prompts.html");

        driver.findElement(By.xpath("//button[@onclick=\"alert('Simple alert!')\"]")).click();

        Thread.sleep(4000);

        Alert alert = driver.switchTo().alert();
        alert.accept();

    }
}
