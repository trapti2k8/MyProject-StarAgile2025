package com.LMSAssignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class A01NavigationToWebsite {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://www.iplt20.com/points-table/men/2024");
		 
           //Display list of all the Teams
			List<WebElement>headers = driver.findElements(By.xpath("//*[@id=\"pointsdata\"]/tr/td/div/h2"));
			System.out.println("Header Team");

			for(WebElement td : headers)
				System.out.println(td.getText());
		
			//Display all result of each team about N W L
			List<WebElement>rows = driver.findElements(By.xpath("//table[@id='pointsdata']/tbody/tr"));
			System.out.println("Team\t\tM\tW\tL\tNRR\tPts");

             driver.close();
			}
 }
