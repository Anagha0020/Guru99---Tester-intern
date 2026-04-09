package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseClass {

    public static WebDriver driver;

    @BeforeTest
    public void launchBrowser() {
        // Setup Chrome Driver
        System.setProperty("driver.gecko.driver", "C:\\Users\\Asus\\Downloads\\geckodriver-v0.34.0-win64\\geckodriver.exe"); 
        driver = new FirefoxDriver();
        
        // Maximize window
        driver.manage().window().maximize();
        
        // Open the URL
        driver.get("https://demo.guru99.com/telecom/index.html");
        
        System.out.println("Browser Launched Successfully");
    }

    @AfterTest
    public void closeBrowser() {
        // Close the browser after all tests are done
        if (driver != null) {
            driver.quit();
            System.out.println("Browser Closed Successfully");
        }
    }
}