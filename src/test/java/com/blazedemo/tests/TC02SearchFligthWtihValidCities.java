package com.blazedemo.tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;

public class TC02SearchFligthWtihValidCities {
	WebDriver driver;
  @Test(groups = {"functional"})
  public void BookFlightWithDesiredCities() {
	//Check drop down for departure and destination city
	new Select(driver.findElement(By.xpath("(//select[@class='form-inline'])[1]"))).selectByVisibleText("Portland");
	new Select(driver.findElement(By.xpath("(//select[@class='form-inline'])[2]"))).selectByVisibleText("London");
	//Click on find flights
	driver.findElement(By.cssSelector("input[type='submit']")).click();
	System.out.println("Title:" + driver.getTitle());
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
	  driver.close(); 
  }

}
