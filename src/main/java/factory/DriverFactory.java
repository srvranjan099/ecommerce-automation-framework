package factory;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import utils.ConfigReader;

public class DriverFactory {
	 public static WebDriver initializeDriver(){
		 ConfigReader config =new ConfigReader();
		 WebDriver driver;
		 driver=null;
		 if(config.getBrowser().equalsIgnoreCase("chrome")) {
			 driver=new ChromeDriver();
		 }
		 driver.manage().window().maximize();
		 driver.get(config.getUrl());
		 
		 return driver;

	    }


}
