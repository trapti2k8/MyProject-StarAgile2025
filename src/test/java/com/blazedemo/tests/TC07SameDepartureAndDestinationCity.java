package com.blazedemo.tests;

import java.io.File;
import java.time.Duration;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TC07SameDepartureAndDestinationCity {
	WebDriver driver;

	@Test(groups = {"negative"})
	public void SameTravelCities() throws InterruptedException {
		// Check drop down for departure and destination city
		new Select(driver.findElement(By.xpath("(//select[@class='form-inline'])[1]"))).selectByVisibleText("Portland");
		new Select(driver.findElement(By.xpath("(//select[@class='form-inline'])[2]"))).selectByVisibleText("Portland");
		// Click on find flights
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr[1]/td[1]/input")).click();
		// Fill the details in flight booking form
		driver.findElement(By.id("inputName")).sendKeys("Rima");// Name
		driver.findElement(By.id("address")).sendKeys("510-A,Vijay Nagr");// Address
		driver.findElement(By.id("city")).sendKeys("Surat");// City
		driver.findElement(By.id("state")).sendKeys("Gujrat");// State
		driver.findElement(By.id("zipCode")).sendKeys("452010");// Zip code

		WebElement cardTypedropDown = driver.findElement(By.xpath("//*[@id=\"cardType\"]"));// Visa Card
		Thread.sleep(1000);
		cardTypedropDown.sendKeys(Keys.ARROW_DOWN);
		cardTypedropDown.sendKeys(Keys.ENTER);
		driver.findElement(By.id("creditCardNumber")).sendKeys("abce645tyet6487");// Blank Credit card number
		driver.findElement(By.id("creditCardMonth")).sendKeys("11");// Month
		driver.findElement(By.id("creditCardYear")).sendKeys("2020");// Year
		driver.findElement(By.id("nameOnCard")).sendKeys("RSharma");// Name on Card
		// Click on Purchase Flight
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		// Display confirmation page
		String actualUrl = "https://blazedemo.com/";
		String expectedUrl = "https://blazedemo.com/confirmation.php";

		// Assert that the URL is as expected

		Assert.assertEquals(actualUrl, expectedUrl, "Wrong URL after booking flight!");
		System.out.println("Negative Test Case is Pass");
		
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
