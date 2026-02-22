package com.Utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
	  private static Properties prop = new Properties();

	    public static void load(String filePath) {
	        try {
	            FileInputStream fis = new FileInputStream(filePath);
	            prop.load(fis);
	        } catch (Exception e) {
	            System.out.println("Unable to load config file: " + e.getMessage());
	        }
	    }

	    public static String get(String key) {
	        return prop.getProperty(key);
	 }
}
