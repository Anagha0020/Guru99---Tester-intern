package base;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

// Extend BaseClass to use the driver
public class LoginTest extends BaseClass {

    @Test(priority = 1)
    public void testValidLogin() throws InterruptedException {
        System.out.println("--- Starting Valid Login Test ---");

        // 1. Enter User ID
        driver.findElement(By.name("uid")).sendKeys("mngr349266"); // Replace with your actual ID
        
        // 2. Enter Password
        driver.findElement(By.name("password")).sendKeys("abarytY"); // Replace with your actual Password
        
        // 3. Click Login Button
        driver.findElement(By.name("btnLogin")).click();
        
        // Wait for page to load (Simple wait for beginners)
        Thread.sleep(2000);

        // 4. Verify Login Success by checking the title or a specific element
        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.contains("Guru99 Bank Manager HomePage"), "Login Failed!");
        
        System.out.println("Login Successful. Title: " + actualTitle);
    }

    @Test(priority = 2)
    public void testInvalidLogin() throws InterruptedException {
        System.out.println("--- Starting Invalid Login Test ---");

        // 1. Enter Wrong User ID
        driver.findElement(By.name("uid")).sendKeys("wrongUser");
        
        // 2. Enter Wrong Password
        driver.findElement(By.name("password")).sendKeys("wrongPass");
        
        // 3. Click Login Button
        driver.findElement(By.name("btnLogin")).click();
        
        // Wait for alert
        Thread.sleep(1000);

        // 4. Handle Alert and Verify Error Message
        try {
            String alertText = driver.switchTo().alert().getText();
            System.out.println("Alert Message: " + alertText);
            
            // Accept the alert to close it
            driver.switchTo().alert().accept();
            
            Assert.assertTrue(alertText.contains("User or Password is not valid"), "Error message mismatch");
            System.out.println("Invalid Login Test Passed");
            
        } catch (Exception e) {
            Assert.fail("No Alert appeared for invalid login");
        }
    }
}
