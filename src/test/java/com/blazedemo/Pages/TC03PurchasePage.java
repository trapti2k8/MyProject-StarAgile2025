package com.blazedemo.Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TC03PurchasePage {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://blazedemo.com/");
		 System.out.println("Home page loaded successfully");
		 
	 //Choose Departure and Destination city
	new Select(driver.findElement(By.xpath("(//select[@class='form-inline'])[1]"))).selectByValue("DepartureCity");
	new Select(driver.findElement(By.xpath("(//select[@class='form-inline'])[2]"))).selectByValue("DestinationCity");  
	//Click on find flights
	driver.findElement(By.cssSelector("input[type='submit']")).click();
   // choose flight 
	driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr[1]/td[1]/input")).click();
	//Fill the form
	driver.findElement(By.id("inputName")).sendKeys("Name");
	driver.findElement(By.id("address")).sendKeys("Address");
	driver.findElement(By.id("city")).sendKeys("City");      
	driver.findElement(By.id("state")).sendKeys("State");
	driver.findElement(By.id("zipCode")).sendKeys("Zipcode");
	
	WebElement cardTypedropDown =driver.findElement(By.xpath("Visa Crad"));   
	Thread.sleep(1000);
	cardTypedropDown.sendKeys(Keys.ARROW_DOWN);
	cardTypedropDown.sendKeys(Keys.ENTER);
	driver.findElement(By.id("creditCardNumber")).sendKeys("Credit Card");
	driver.findElement(By.id("creditCardMonth")).sendKeys("Month");
	driver.findElement(By.id("creditCardYear")).sendKeys("Year");
	driver.findElement(By.id("nameOnCard")).sendKeys("Name on Card");
	//Click on Purchase Flight
	driver.findElement(By.cssSelector("input[type='submit']")).click();
     //Display     
	System.out.println("Title :" + driver.getTitle());
	
	
	driver.close();
         
         
	

	}

}
