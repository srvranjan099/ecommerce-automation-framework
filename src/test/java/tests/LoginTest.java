package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {
	
	@Test 
	public void launchBrowser() {
		ConfigReader config =new ConfigReader();
		LoginPage loginpg=new LoginPage(driver);
		loginpg.login(config.getProperty("username"),config.getProperty("password"));
		Assert.assertEquals(loginpg.getProductsTitle(), "Products");
				
		
		
	}

}
