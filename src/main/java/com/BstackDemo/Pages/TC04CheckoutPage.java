package com.BstackDemo.Pages;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;

public class TC04CheckoutPage {
	WebDriver driver;
  @Test
  public void verifyCheckoutPage() {
	  // Enter Login Credentials
	  driver.findElement(By.id("signin")).click();
	  new Select(driver.findElement(By.xpath("//*[@id=\"username\"]/div/div[1]"))).selectByVisibleText("Username");
	  new Select(driver.findElement(By.xpath("//*[@id=\"password\"]/div/div[1]"))).selectByVisibleText("Password");
	  driver.findElement(By.xpath("//*[@id=\"login-btn\"]")).click();
	  // Click on desired product 
	  driver.findElement(By.xpath("//span[normalize-space()='Google']")).click();
	  //Click on add to cart button
	  driver.findElement(By.xpath("//*[@id=\"19\"]/div[4]")).click();
	 //Click on cart 
	  driver.findElement(By.xpath("//span[@class='bag bag--float-cart-closed']")).click();
	 //Display Confirmation Page
	  System.out.println("Title:" + driver.getTitle());
	  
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
