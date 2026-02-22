package com.blazedemo.Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TC02ReservePage {

	public static void main(String[] args) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			 driver.get("https://blazedemo.com/");
			 System.out.println("Home page loaded successfully");
			 
	 //Choose Departure and Destination city
		new Select(driver.findElement(By.xpath("(//select[@class='form-inline'])[1]"))).selectByVisibleText("city");
		new Select(driver.findElement(By.xpath("(//select[@class='form-inline'])[2]"))).selectByVisibleText("city"); 
	//Click on find flights
		driver.findElement(By.cssSelector("input[type='submit']")).click();
       
		driver.close();
		
	}
		}


