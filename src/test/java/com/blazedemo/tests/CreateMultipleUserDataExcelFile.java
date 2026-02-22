package com.blazedemo.tests;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class CreateMultipleUserDataExcelFile {
	File file;
	FileOutputStream fos;
	XSSFWorkbook wb;
	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;
	
  @Test 
  public void writeToExcel() {
	  row = sheet.createRow(0);
	  
	  cell = row.createCell(0);
	  cell.setCellValue("Departure City");
		
		cell = row.createCell(1);
		cell.setCellValue("Destination City");

		cell = row.createCell(2);
		cell.setCellValue("Name");
		
		cell = row.createCell(3);
		cell.setCellValue("Address");
		
		cell = row.createCell(4);
		cell.setCellValue("City");
		
		cell = row.createCell(5);
		cell.setCellValue("State");
		
		cell = row.createCell(6);
		cell.setCellValue("Zip Code");
		
		cell = row.createCell(7);
		cell.setCellValue("Card Type");
		
		cell = row.createCell(8);
		cell.setCellValue("Credit Card Number");
		
		cell = row.createCell(9);
		cell.setCellValue("Month");
		
		cell = row.createCell(10);
		cell.setCellValue("Year");
		
		cell = row.createCell(11);
		cell.setCellValue("Name on Card");
		// Create Data for First User
		
		sheet.createRow(1).createCell(0).setCellValue("Boston");
		sheet.getRow(1).createCell(1).setCellValue("NewYork");
		sheet.getRow(1).createCell(2).setCellValue("Joshna Kumar");
		sheet.getRow(1).createCell(3).setCellValue("501-A,Vijay Nagar");
		sheet.getRow(1).createCell(4).setCellValue("Indore");
		sheet.getRow(1).createCell(5).setCellValue("M.P");
		sheet.getRow(1).createCell(6).setCellValue("450010");
		sheet.getRow(1).createCell(7).setCellValue("American Express");
		sheet.getRow(1).createCell(8).setCellValue("3782123487651234");
		sheet.getRow(1).createCell(9).setCellValue("11");
		sheet.getRow(1).createCell(10).setCellValue("2019");
		sheet.getRow(1).createCell(11).setCellValue("JKumar");
		
		// Create Data for Second  User
		sheet.createRow(2).createCell(0).setCellValue("Boston");
		sheet.getRow(2).createCell(1).setCellValue("NewYork");
		sheet.getRow(2).createCell(2).setCellValue("Rohini Dube");
		sheet.getRow(2).createCell(3).setCellValue("Kothrud");
		sheet.getRow(2).createCell(4).setCellValue("Pune");
		sheet.getRow(2).createCell(5).setCellValue("Maharastra");
		sheet.getRow(2).createCell(6).setCellValue("400019");
		sheet.getRow(2).createCell(7).setCellValue("Diner's Club");
		sheet.getRow(2).createCell(8).setCellValue("3782123487654321");
		sheet.getRow(2).createCell(9).setCellValue("12");
		sheet.getRow(2).createCell(10).setCellValue("2017");
		sheet.getRow(2).createCell(11).setCellValue("RDube");
        // Create Data for Third User
		sheet.createRow(3).createCell(0).setCellValue("Boston");
		sheet.getRow(3).createCell(1).setCellValue("NewYork");
		sheet.getRow(3).createCell(2).setCellValue("Supriya Kale");
		sheet.getRow(3).createCell(3).setCellValue("132-B, Vallabh Nagar");
		sheet.getRow(3).createCell(4).setCellValue("Noida");
		sheet.getRow(3).createCell(5).setCellValue("New Delhi");
		sheet.getRow(3).createCell(6).setCellValue("110001");
		sheet.getRow(3).createCell(7).setCellValue("American Express");
		sheet.getRow(3).createCell(8).setCellValue("3782123487652873");
		sheet.getRow(3).createCell(9).setCellValue("09");
		sheet.getRow(3).createCell(10).setCellValue("2022");
		sheet.getRow(3).createCell(11).setCellValue("SKale");
        //Create Data for Fourth User
		sheet.createRow(4).createCell(0).setCellValue("Boston");
		sheet.getRow(4).createCell(1).setCellValue("NewYork");
		sheet.getRow(4).createCell(2).setCellValue("Siddhath Sharma");
		sheet.getRow(4).createCell(3).setCellValue("89,Imali Bazar");
		sheet.getRow(4).createCell(4).setCellValue("Jodhpur");
		sheet.getRow(4).createCell(5).setCellValue("Rajsthan");
		sheet.getRow(4).createCell(6).setCellValue("342001");
		sheet.getRow(4).createCell(7).setCellValue("American Express");
		sheet.getRow(4).createCell(8).setCellValue("3782123487652873");
		sheet.getRow(4).createCell(9).setCellValue("11");
		sheet.getRow(4).createCell(10).setCellValue("2020");
		sheet.getRow(4).createCell(11).setCellValue("SSharma");
  
  }
 
  @BeforeTest
  public void beforeTest()throws FileNotFoundException {
	  file = new File("BookingFlightDataFile1.xls");
		fos = new FileOutputStream(file);
		wb = new XSSFWorkbook();
		sheet = wb.createSheet("My Sheet1");	//Will create sheet with name Sheet0
  }

  @AfterTest
  public void afterTest()throws IOException {
	  wb.write(fos);
		wb.close();
		fos.close();
		 System.out.println("✅ Excel file created successfully at: " + file.getAbsolutePath());
  }

}
