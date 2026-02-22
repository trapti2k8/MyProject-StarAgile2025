package com.blazedemo.tests;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.NoSuchElementException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class TC04BookigFlightForMultipleUsers {
	//String fPath = "\\src\\test\\resources\\MultipleBookingsData.xlsx";
	String filePath = System.getProperty("user.dir") + "\\src\\test\\resources\\MultipleBookingsData.xlsx";
	WebDriver driver;
    File file;
	FileInputStream fis;
	FileOutputStream fos;
	XSSFWorkbook wb;
	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;
	
	int index = 1;
  @Test(dataProvider = "getData")
    public void flightBookingMultipleUsers(String dep,String des,String fn,
		  String ad,String ct,String st,String zip,String Cty,String ccn,
		  String mon,String yr,String noc) throws InterruptedException, IOException {
	//Choose Departure and Destination city
	new Select(driver.findElement(By.xpath("(//select[@class='form-inline'])[1]"))).selectByValue("Boston");
	new Select(driver.findElement(By.xpath("(//select[@class='form-inline'])[2]"))).selectByValue("New York");  
	//Click on find flights
	driver.findElement(By.xpath("/html/body/div[3]/form/div/input")).click();
	// choose flight 
	driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr[1]/td[1]/input")).click();
	//Fill the booking form
	driver.findElement(By.id("inputName")).sendKeys(fn);//Name
	driver.findElement(By.id("address")).sendKeys(ad);//Address
    driver.findElement(By.id("city")).sendKeys(ct);//City       
	driver.findElement(By.id("state")).sendKeys(st);//State
	driver.findElement(By.id("zipCode")).sendKeys(zip);//Zip code  
			
	WebElement cardTypedropDown =driver.findElement(By.id("cardType"));//Visa Card   
	Thread.sleep(1000);
	cardTypedropDown.sendKeys(Keys.ARROW_DOWN);
	cardTypedropDown.sendKeys(Keys.ENTER);
	driver.findElement(By.id("creditCardNumber")).sendKeys(ccn);//Credit card number
	driver.findElement(By.id("creditCardMonth")).sendKeys(mon);//Month
	driver.findElement(By.id("creditCardYear")).sendKeys(yr);//Year
	driver.findElement(By.id("nameOnCard")).sendKeys(noc);//Name on Card
	
	// Purchase Flight
	driver.findElement(By.xpath("/html/body/div[2]/form/div[11]/div/input")).click();

	// Assert that the confirmation page title contains expected text
	String expectedTitle = "BlazeDemo Confirmation";
	String actualTitle = driver.getTitle();
	Assert.assertTrue(actualTitle.contains(expectedTitle),
	        "Expected page title to contain: " + expectedTitle + " but found: " + actualTitle);

	
	// Verify success
    try {
        String msg = driver.findElement(By.tagName("h1")).getText();
        System.out.println(" Booking Success for " + fn + ": " + msg);
   } catch (NoSuchElementException e) {
       System.out.println("Booking Failed for " + fn + " - Confirmation message not found");
    }

   
}

  
  @AfterMethod
  
  public void resetPage() {
	    driver.get("https://blazedemo.com/");
  }
    //Excel based
  @DataProvider(name = "getData")//Excel based
 
	  public Object[][] getData() throws IOException {
	        FileInputStream fis = new FileInputStream(filePath);
	        XSSFWorkbook wb = new XSSFWorkbook(fis);
	        XSSFSheet sheet = wb.getSheetAt(0);

	        int rows = sheet.getPhysicalNumberOfRows();
	        int cols = sheet.getRow(0).getPhysicalNumberOfCells();

	        Object[][] data = new Object[rows - 1][cols];
	        for (int i = 1; i < rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                data[i - 1][j] = sheet.getRow(i).getCell(j).toString();
	            }
	        }

	        wb.close();
	        fis.close();
	        return data;
	    }
    @BeforeTest
     public void beforeTest() throws IOException {
	 
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://blazedemo.com/");
  }

  @AfterTest
  public void afterTest() throws IOException {
	  if (wb != null) wb.close();
      if (fis != null) fis.close();
      if (driver != null) driver.quit();
      }
    }
