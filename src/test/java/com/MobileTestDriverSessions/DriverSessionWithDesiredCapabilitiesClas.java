package com.MobileTestDriverSessions;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class DriverSessionWithDesiredCapabilitiesClas {
  @Test
  public void testDriverSession() throws MalformedURLException, URISyntaxException {
	  DesiredCapabilities cap=new  DesiredCapabilities();
	  cap.setCapability("plateformName", "Andorid");
	  cap.setCapability("appium:automationName","uiautomator2");
	  cap.setCapability("appium:deviceName","pixel_9a");
	  cap.setCapability("appium:udid","emmulator-5037");
	  String path=System.getProperty("user.dir")+"//src//test//resource//ApiDemos-debug.apk";
	  cap.setCapability("appium:", "path");
	  
	  //send request to server(server address)
	  URL serverUrl=new URI("http://0.0.0.0:4723").toURL();
	 
	  //create appium driver session for android platform
	  //AppiumDriver is class and AndroidDriver is class
	  AppiumDriver driver=new AndroidDriver(serverUrl,cap);
	  System.out.println("Session id is: "+driver.getSessionId());
	  
	  
	  
	  
  }
}
