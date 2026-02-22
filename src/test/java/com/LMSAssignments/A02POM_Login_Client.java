package com.LMSAssignments;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class A02POM_Login_Client {
	WebDriver driver;
	LoginUtility r1;
	@Test
	public void login() {
		r1.enterUsername("student");
		r1.enterPassword("Password123");
		r1.clickOnSubmitButton();
	}
	@BeforeTest
	public void beforeTest() {
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://practicetestautomation.com/practice-test-login/");
		r1 = new LoginUtility(driver);
	}
	
	@AfterTest
	public void afterTest() {
		driver.close();
     }
    }