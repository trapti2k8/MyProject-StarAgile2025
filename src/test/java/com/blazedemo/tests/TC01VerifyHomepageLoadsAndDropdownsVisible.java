package com.blazedemo.tests;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;

public class TC01VerifyHomepageLoadsAndDropdownsVisible {
	WebDriver driver;

	  //Verification  for cities drop down
	    By fromCity = By.name("fromPort");
	    By toCity = By.name("toPort");
	  
	
  @Test(groups = {"smoke"})
  public void HomePageVerify() {
	 //Verify HomePage
	System.out.println("Title:"+ driver.getTitle());
	
	//  cities drop-downs
	Assert.assertTrue(driver.findElement(fromCity).isDisplayed());
	Assert.assertTrue(driver.findElement(toCity).isDisplayed());  
	System.out.println("Home Page loaded and dropdowns are visible");
  }
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://blazedemo.com/");
  }

  @AfterTest
  public void afterTest() {
	  if (driver != null) {
	  driver.close(); 
  }
  }
}
