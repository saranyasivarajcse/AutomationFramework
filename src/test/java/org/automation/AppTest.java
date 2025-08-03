package org.automation;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

/**
 * Unit test for simple App.
 */
public class AppTest  extends TestBase {
    @Test
    public void testCase1() throws IOException {
        System.out.println("Success in starting");
        //driver.get("");
        setupDrive("chrome");
        driver.get("https://demoqa.com/upload-download");
        driver.findElement(By.id("uploadFile")).sendKeys(System.getProperty("user.dir")+"/screenshot.png");
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File f = screenshot.getScreenshotAs(OutputType.FILE);
        File f1 = new File("screenshot.png");
        FileUtils.copyFile(f,f1);
    }
}

