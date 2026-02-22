package com.LMSAssignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class A04RegistrationForm_Blogspot {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/?m=1");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		
		// Enter form details
        driver.findElement(By.id("name")).sendKeys("Nikita Sharma");
        driver.findElement(By.id("email")).sendKeys("snikki2025@gmail.com");
        driver.findElement(By.id("phone")).sendKeys("9893427884");
        driver.findElement(By.id("textarea")).sendKeys("510-A, MahaLaxmi Nagar, Indore");

		
	// Gender
    WebElement geFemale = driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[1]/div[1]/div/div/div/div/div[2]/div[3]/div[2]/input"));
		geFemale.click();
		
	//Enter specific day
	WebElement sunday = driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[1]/div[1]/div/div/div/div/div[2]/div[4]/div[1]/input"));
		sunday.click();
		
		
	WebElement countryDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"country\"]")));    
	Select country = new  Select(countryDropdown);
	driver.findElement(By.xpath("//*[@id=\"country\"]/option[10]")).click();
		
	//Mutiple  selection (colors)
	WebElement colorsDropdown = driver.findElement(By.id("colors"));
	Select multiSelectColors = new Select(colorsDropdown);
		
	driver.findElement(By.xpath("//*[@id=\"colors\"]/option[3]")).click();
	driver.findElement(By.xpath("//*[@id=\"colors\"]/option[2]")).click();
		
		System.out.println("Selected colors :"+"Green"+ "Blue");
		multiSelectColors.getAllSelectedOptions().forEach(
				option -> System.out.println(option.getText())
				); 
		
		WebElement animalDropdown = driver.findElement(By.id("animals"));
		Select multiSelectAnimals = new Select(animalDropdown);
		
		driver.findElement(By.xpath("//*[@id=\"animals\"]/option[1]")).click();
		driver.findElement(By.xpath("//*[@id=\"animals\"]/option[4]")).click();
		
		
		System.out.println("Selcted animals:"+"Cat"+"Dog");
		multiSelectAnimals.getAllSelectedOptions().
	    		  forEach(
	                option -> System.out.println(option.getText()));
        driver.close();
	}
  }

		
	   
    