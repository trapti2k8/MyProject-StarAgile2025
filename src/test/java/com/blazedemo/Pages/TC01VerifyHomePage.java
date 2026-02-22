package com.blazedemo.Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC01VerifyHomePage {
	
	    public static void main(String[] args) {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize(); 
	        driver.get("https://www.bstackdemo.com/");
	        System.out.println("Homepage opened successfully!");
	        driver.quit();
	    }
	}
