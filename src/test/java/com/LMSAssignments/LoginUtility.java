package com.LMSAssignments;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginUtility {
	WebDriver driver;
	 @FindBy(id="username")WebElement username;
	 @FindBy(id="password")WebElement password;
	 @FindBy(xpath ="//button[@id='submit']")WebElement submit;
	 
	public  LoginUtility(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
 
	public void enterUsername(String un) {
		username.sendKeys(un);
	}

	public void enterPassword(String ps) {
		password.sendKeys(ps);
	}
	public void clickOnSubmitButton() {
		submit.click();;

    }
 }