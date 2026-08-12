package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductsPage extends BasePage {
	public ProductsPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(className = "title")
	private WebElement productsTitle;
	
	public String getProductsTitle() {
		return productsTitle.getText();
	}

}
