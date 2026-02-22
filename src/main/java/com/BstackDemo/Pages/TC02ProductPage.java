package com.BstackDemo.Pages;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;

public class TC02ProductPage {
	WebDriver driver;
	
  @Test
  public void verifyProductPage() {
	  // Enter Login Credentials
	  driver.findElement(By.id("signin")).click();
	  new Select(driver.findElement(By.xpath("//*[@id=\"username\"]/div/div[1]"))).selectByVisibleText("Username");
	  new Select(driver.findElement(By.xpath("//*[@id=\"password\"]/div/div[1]"))).selectByVisibleText("Password");
	  driver.findElement(By.xpath("//*[@id=\"login-btn\"]")).click();
	  // Click on desired product 
	  driver.findElement(By.xpath("//span[normalize-space()='Google']")).click();
	  // Display after login page      
	  System.out.println("Ttitle:" + driver.getTitle());
	  
	  
  }
  @BeforeTest
  public void beforeTest() {
	  WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://bstackdemo.com/");

  }

  @AfterTest
  public void afterTest() {
	  driver.close();
  }

}
