package ReportsDemo;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotDemo {

    @Test
    public void screenshotDemo() throws IOException {

        WebDriver driver = new ChromeDriver(); // opens browser
        driver.manage().window().maximize(); // maximizes window
        driver.get("https://google.com"); // opens url

        // 1. create the object reference of TakesScreenshot, assign drive to it
        // type cast driver to  TakesScreenshot

        TakesScreenshot ts = (TakesScreenshot) driver;

        // 2. call the method getScreenshotAs() using ts

        File scrFile = ts.getScreenshotAs(OutputType.FILE);

        // 3. copy this file object into a real image file

        String timeStamp = new SimpleDateFormat("_ddMMyyyy_hhmmss").format(new Date());

        String fileName = "IMG"+timeStamp+".png";

        FileUtils.copyFile(scrFile,new File("screenshots/"+fileName));


    }
    }
