package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class LoginPage extends BasePage {
	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(id="user-name")
	private WebElement userNameField;
	
	@FindBy(id="password")
	private WebElement passwordField;
	
	@FindBy(xpath = "//input[@id='login-button']")
	private WebElement loginButton;
	

	
	public void login(String username, String password) {
		userNameField.sendKeys(username);
		passwordField.sendKeys(password);
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		loginButton.click();
	}
	

}
