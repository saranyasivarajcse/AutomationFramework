package org.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestBase {
    public static WebDriver driver;
    public void setupDrive(String browserType){
      if(browserType.equalsIgnoreCase("chrome")) {
          driver = new ChromeDriver();
      } else if (browserType.equalsIgnoreCase("firefox")) {
          driver = new FirefoxDriver();

      }
    }
    }






