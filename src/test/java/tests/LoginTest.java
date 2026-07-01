package tests;

import org.testng.annotations.Test;

import base.BaseTest;

public class LoginTest extends BaseTest {
	
	@Test 
	public void launchBrowser() {
		driver.get("https://www.google.com");
	}

}
