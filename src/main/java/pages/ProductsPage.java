package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BaseTest;

public class ProductsPage {
	private WebDriver driver;
    
	//Need to write locators before constructor and methods - best practice in real world
	private By productTitle = By.xpath("//span[contains(text(), 'Products')]");
	private By addBikeLightToCart = By.id("add-to-cart-sauce-labs-bike-light");
	private By cartBadge = By.className("shopping_cart_badge");
	
	public ProductsPage() {
		this.driver = BaseTest.getDriver();
	}

	

	public String getPageTitle() {
		return driver.findElement(productTitle).getText();
	}

	public void addBikeLightToCart() {
		driver.findElement(addBikeLightToCart).click();
	}

	public String getCartBadgeCount() {
		return driver.findElement(cartBadge).getText();
	}

}
