package Assertion;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginDemoWithAssert {

    @Test
    public void loginTest1() {

        WebDriver driver = new ChromeDriver(); // opens browser
        driver.manage().window().maximize(); // maximizes window
        driver.get("https://stock.scriptinglogic.in/"); // opens url

        WebElement txtUsername = driver.findElement(By.xpath("//input[@id='login-username']")); // username is defined
        txtUsername.sendKeys("admin"); // username is entered

        WebElement txtPassword = driver.findElement(By.xpath("//input[@id='login-password']"));
        txtPassword.sendKeys("admin1");

        WebElement btnLogin = driver.findElement(By.xpath("//input[@name='submit']"));
        btnLogin.click();

    /*    String expected = "https://stock.scriptinglogic.in/dashboard.php";
        String actual = driver.getCurrentUrl();*/
      /*  String expected = "POSNIC - Dashboard";
        String actual = driver.getTitle();*/


        String expected = "Dashboard";
        String actual = "";
        try {
              actual = driver.findElement(By.xpath("//a[@class='active-tab dashboard-tab']")).getText();
        }
        catch (Exception e)
        {

        }
        System.out.println("expected="+expected);
        System.out.println("actual=" +actual);

        Assert.assertEquals(actual,expected,"This is not a dashboard");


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

        String expected = "Wrong Username or Password";
        String actual = "";
        try {
            actual = driver.findElement(By.xpath("//div[contains(@class,'error')]")).getText();
        }
        catch (Exception e)
        {

        }
        System.out.println("expected="+expected);
        System.out.println("actual=" +actual);

        Assert.assertEquals(actual,expected,"incorrect or no error message");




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


    @Test
    public void adddCustomerTest() {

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

        driver.findElement(By.xpath("//input[@value='Add']")).click();

        String expected = "Please enter a Customer Name".toUpperCase();
        String actual = "";
        try {
            actual = driver.findElement(By.xpath("//label[contains(@class,'error')]")).getText();
        }
        catch (Exception e)
        {

        }
        System.out.println("expected="+expected);
        System.out.println("actual=" +actual);

        Assert.assertEquals(actual,expected,"incorrect or no error message");
    }
}
