package ExtentReportsDemo;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;

import static ExtentReportsDemo.lib.ForExtentReport.reportScreenshot;

public class LoginDemo1 {
    ExtentReports extent;

    @BeforeClass
    public void initExtent()
    {
        ExtentSparkReporter reporter = new ExtentSparkReporter("Reports/report.html");
        extent = new ExtentReports();
        extent.attachReporter(reporter);
    }

    @AfterClass
    public void writeToReport()
    {
        extent.flush();
    }

    @Test
    public void loginTest1() throws IOException {

        ExtentTest test = extent.createTest("valid login");

        WebDriver driver = new ChromeDriver(); // opens browser
        driver.manage().window().maximize(); // maximizes window
        driver.get("https://stock.scriptinglogic.in/"); // opens url

        WebElement txtUsername = driver.findElement(By.xpath("//input[@id='login-username']")); // username is defined
        txtUsername.sendKeys("admin"); // username is entered

        WebElement txtPassword = driver.findElement(By.xpath("//input[@id='login-password']"));
        txtPassword.sendKeys("admin");

        WebElement btnLogin = driver.findElement(By.xpath("//input[@name='submit']"));
        btnLogin.click();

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

        try {
            Assert.assertEquals(actual, expected, "This is not a dashboard");
            test.pass("this test is passed");
        }
        catch (AssertionError e)
        {
            test.fail(e.getMessage());
            test.addScreenCaptureFromPath("./screenshots/"+reportScreenshot(driver));
        }
    }

    @Test
    public void loginTest2() throws IOException {

        ExtentTest test = extent.createTest("invalid login");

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



        try {
            Assert.assertEquals(actual,expected,"incorrect or no error message");
            test.pass("this test is passed");
        }
        catch (AssertionError e)
        {
            test.fail(e.getMessage());
            test.addScreenCaptureFromPath("./screenshots/"+reportScreenshot(driver));
        }
    }

    @Test
    public void loginTest3() throws IOException {

        ExtentTest test = extent.createTest("blank login");

        WebDriver driver = new ChromeDriver(); // opens browser
        driver.manage().window().maximize(); // maximizes window
        driver.get("https://stock.scriptinglogic.in/"); // opens url

        WebElement txtUsername = driver.findElement(By.xpath("//input[@id='login-username']")); // username is defined
        txtUsername.sendKeys(""); // username is entered

        WebElement txtPassword = driver.findElement(By.xpath("//input[@id='login-password']"));
        txtPassword.sendKeys("");

        WebElement btnLogin = driver.findElement(By.xpath("//input[@name='submit']"));
        btnLogin.click();

        String expected = "Wrong Username or Password";
        String actual = driver.getTitle();

        System.out.println("expected="+expected);
        System.out.println("actual=" +actual);


        try {
            Assert.assertEquals(actual,expected,"incorrect or no error message");
            test.pass("this test is passed");
        }
        catch (AssertionError e)
        {
            test.fail(e.getMessage());
            test.addScreenCaptureFromPath("./screenshots/"+reportScreenshot(driver));
        }
    }
}
