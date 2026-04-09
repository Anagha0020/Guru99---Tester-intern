package base;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;


// Extend BaseClass to use the driver
public class TestData extends BaseClass {

    @Test(priority = 3)
    public void testAddNewCustomer() throws InterruptedException {
        System.out.println("--- Starting Add Customer Test ---");

        // 1. Login First (Required before adding customer)
        driver.findElement(By.name("uid")).sendKeys("mngr349266"); // Replace with your actual ID
        driver.findElement(By.name("password")).sendKeys("abarytY"); // Replace with your actual Password
        driver.findElement(By.name("btnLogin")).click();
        Thread.sleep(2000);

        // 2. Click on "New Customer" Link
        driver.findElement(By.linkText("New Customer")).click();
        Thread.sleep(1000);

        // 3. Fill Customer Details
        driver.findElement(By.name("name")).sendKeys("Anagha S S");
        
        // Select Gender (Radio Button)
        driver.findElement(By.xpath("//input[@value='m']")).click(); 
        
        driver.findElement(By.name("dob")).sendKeys("1995-05-15");
        driver.findElement(By.name("addr")).sendKeys("123 Test Street, Kerala");
        driver.findElement(By.name("city")).sendKeys("Trivandrum");
        driver.findElement(By.name("state")).sendKeys("Kerala");
        driver.findElement(By.name("pinno")).sendKeys("695001");
        driver.findElement(By.name("phoneno")).sendKeys("9876543210");
        
        // Generate a unique email to avoid duplicates
        String email = "anagha.test" + System.currentTimeMillis() + "@gmail.com";
        driver.findElement(By.name("emailid")).sendKeys(email);
        
        driver.findElement(By.name("password")).sendKeys("test123");

        // 4. Submit Form
        driver.findElement(By.name("sub")).click();
        Thread.sleep(2000);

        // 5. Verify Success Message
        String successMsg = driver.findElement(By.tagName("tbody")).getText();
        Assert.assertTrue(successMsg.contains("Customer Registered Successfully!"), "Customer Registration Failed");
        
        System.out.println("Customer Added Successfully!");
    }
}