package ExtentReportsDemo.lib;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ForExtentReport {

    public  static String reportScreenshot(WebDriver driver) throws IOException {
        // 1. create the object reference of TakesScreenshot, assign drive to it
        // type cast driver to  TakesScreenshot

        TakesScreenshot ts = (TakesScreenshot) driver;

        // 2. call the method getScreenshotAs() using ts

        File scrFile = ts.getScreenshotAs(OutputType.FILE);

        // 3. copy this file object into a real image file

        String timeStamp = new SimpleDateFormat("_ddMMyyyy_hhmmss").format(new Date());

        String fileName = "IMG"+timeStamp+".png";

        FileUtils.copyFile(scrFile,new File("Reports/screenshots/"+fileName));

        return fileName;
    }
}
