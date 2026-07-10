package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	
	@Test 
	public void launchBrowser() {
		LoginPage loginpg=new LoginPage(driver);
		loginpg.login("standard_user", "secret_sauce");
		Assert.assertEquals(loginpg.getProductsTitle(), "Products");
				
		
		
	}

}
