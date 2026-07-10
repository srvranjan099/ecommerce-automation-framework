package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	private WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(id="user-name")
	private WebElement userNameField;
	
	@FindBy(id="password")
	private WebElement passwordField;
	
	@FindBy(xpath = "//input[@id='login-button']")
	private WebElement loginButton;
	
	@FindBy(className = "title")
	private WebElement productsTitle;
	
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
	public String getProductsTitle() {
		return productsTitle.getText();
	}

}
