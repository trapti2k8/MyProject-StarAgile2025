package com.LMSAssignments;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class A05CaptureSceenShot {
	
	public static void main(String[] args) throws Exception{
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	// Enter name Username 
	driver.findElement(By.name("username")).sendKeys("Admin");
		
	// Enter password
	driver.findElement(By.name("password")).sendKeys("admin123");
		
	// Login Button
	driver.findElement(By.xpath("//button[@type='submit']")).click();
		
	// wait for Dash board page to load
	WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(10));
     boolean loginSuccessful = false;
     try {
		wait1.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h6[text()='Dashboard']")));
		
         loginSuccessful = true;
		} catch (Exception e) {
			loginSuccessful = false;
		}
		//Print result
        if(loginSuccessful) {
        	System.out.println("Login Successful");}
       
     File screenShot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
     FileHandler.copy(screenShot, new File("C:\\Users\\HP\\Pictures\\Roblox\\trapti_v.jpg"));
	//new File("Screenshots\\JQuerySS.jpeg" this will create a new file
		
      // logout process
      driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
      driver.findElement(By.xpath("//a[text()=\"Logout\"]")).click();
      driver.close();
      
	}
        }
		


	

