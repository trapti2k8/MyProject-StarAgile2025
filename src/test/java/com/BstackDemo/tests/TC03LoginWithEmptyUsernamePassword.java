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
import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;

import org.openqa.selenium.WebDriver;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class TC03LoginWithEmptyUsernamePassword {
	WebDriver driver;

	@Test
	public void emptyUsernamePassword() throws IOException {
		// Click on Sign In Link
		driver.findElement(By.id("signin")).click();
		// Blank the Username and Password
		// Click on Log In button
		WebElement loginBtn = driver.findElement(By.id("login-btn"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginBtn);

		// Capture the error message
		File screenShot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(screenShot, new File("C:\\Users\\HP\\Pictures\\Roblox\\bstack1.jpg"));
	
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
