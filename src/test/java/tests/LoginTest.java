package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import pages.LoginPage;
import pages.ProductsPage;

public class LoginTest extends BaseTest {
	
	
	@Test(priority = 1, groups = {"regression", "smoke"} )
	@Severity(SeverityLevel.CRITICAL)
	@Description("Verify that a valid user can log in and land on the Products page")
	public void validLogin_shouldLandOnProductsPage() {
		
		LoginPage loginPage = new LoginPage();
		loginPage.login("standard_user", "secret_sauce");
		
		ProductsPage productsPage = new ProductsPage();
		Assert.assertEquals(productsPage.getPageTitle(), "Products");
		System.out.println("Thread running this test: " + Thread.currentThread().getId());
		
	}
	
	@Test(priority = 2, groups = {"regression"}, dependsOnMethods = {"validLogin_shouldLandOnProductsPage"})
	public void addItemToCart_shouldShowCartBadge() {
		LoginPage loginPage = new LoginPage();
	    loginPage.login("standard_user", "secret_sauce");   // <-- log in fresh, since this is a new browser
		ProductsPage productsPage = new ProductsPage();
		productsPage.addBikeLightToCart();
		Assert.assertEquals(productsPage.getCartBadgeCount(), "1");		
	}
	
	@Test(priority = 3, groups = {"regression"})
	public void invalidLogin_shouldShowError() {
		LoginPage loginPage = new LoginPage();
		loginPage.login("123", "123");
		Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"));
	}

}
