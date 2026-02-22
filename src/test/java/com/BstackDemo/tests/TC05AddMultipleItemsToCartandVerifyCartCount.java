package com.BstackDemo.tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;

public class TC05AddMultipleItemsToCartandVerifyCartCount {
	WebDriver driver;

	@Test
	public void addMutipleItemInCart() throws InterruptedException {
		// Click on Sign In Link
		driver.findElement(By.id("signin")).click();
		// Click on Username dropdown
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement usernameDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
		usernameDropdown.click();
		// Click on "demouser" option
		WebElement userOption = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='demouser']")));
		userOption.click();
		// Click on Password dropdown
		WebElement passwordDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
		passwordDropdown.click();
		// Click on "testingisfun99" option
		WebElement passwordOption = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='testingisfun99']")));
		passwordOption.click();

		// Click on Log In button
		WebElement loginBtn = driver.findElement(By.id("login-btn"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginBtn);

		// Add multiple items to cart
		driver.findElement(By.xpath("//*[@id=\"1\"]/div[4]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"2\"]/div[4]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"3\"]/div[4]")).click();
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//*[@id=\"14\"]/div[4]")).click();
		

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
