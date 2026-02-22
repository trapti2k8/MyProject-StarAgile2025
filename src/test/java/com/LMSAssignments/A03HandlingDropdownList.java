package com.LMSAssignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class A03HandlingDropdownList {
	
	public static void main(String[]args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://omayo.blogspot.com/");
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement OlderNewslettersDropdown = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[@id=\"drop1\"]")));
    
    driver.findElement(By.xpath("//*[@id=\"ironman3\"]")).click();
    
      //Create select object
    
   //select selectdoc2= new Select(doc2);
   // Select the value (multiple options)
 
 // Select the value (multiple options)
   //slectdoc2.selectByVisibleText("doc2");
   System.out.println("Selected doc2");
   
   driver.close();
       }
   }