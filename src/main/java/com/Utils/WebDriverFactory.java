package com.Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriver;

	public class WebDriverFactory {

	    public static WebDriver createDriver(String browserName) {
	        WebDriver driver;

	        switch (browserName.toLowerCase()) {
	            case "chromeDriver":
	                driver = new ChromeDriver();
	                break; 

	            case "chrome":
	            default:
	                driver = new ChromeDriver();
	                break;
	        }

	        driver.manage().window().maximize();
	        return driver;
	    }
	}


