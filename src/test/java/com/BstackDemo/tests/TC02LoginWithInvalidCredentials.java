package com.BstackDemo.tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TC02LoginWithInvalidCredentials {
	WebDriver driver;

	@Test
	public void InvalidLoginCredentials() throws IOException, InterruptedException {
		// Click on Sign In Link
		driver.findElement(By.id("signin")).click();
		// Click on Username dropdown
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement usernameDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
		usernameDropdown.click();

		// Type a new username
		WebElement inputBox = wait.until(
				ExpectedConditions.presenceOfElementLocated(By.xpath("//input[contains(@id,'react-select-2-input')]")));
		inputBox.sendKeys("admin123"); // new user

		// Click "Create" option
		WebElement createOption = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'Create')]")));
		createOption.click();
		// Click on Password dropdown
		WebElement passwordDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
		passwordDropdown.click();
		// Click on Log In button
		WebElement loginBtn = driver.findElement(By.id("login-btn"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginBtn);

		Thread.sleep(1000);
		// Capture the error message
		File screenShot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(screenShot, new File("C:\\Users\\HP\\Pictures\\Roblox\\bstack.jpg"));
		System.out.println("Screenshot Captured!!!");
	}

	@BeforeTest
	public void beforeTest() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://bstackdemo.com/");
	}

	@AfterTest
	public void afterTest() {
		driver.close();

	}

}
