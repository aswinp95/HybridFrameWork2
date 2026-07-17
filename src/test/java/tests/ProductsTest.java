package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;

public class ProductsTest extends BaseTest {
	
	@Test(groups={"regression"})
	public void productsPage_shouldDisplaySixItems() {
		LoginPage loginPage = new LoginPage();
		loginPage.login("standard_user", "secret_sauce");
		
		ProductsPage productsPage = new ProductsPage();
		Assert.assertEquals(productsPage.getPageTitle(), "Products");
		System.out.println("Thread running this test: " + Thread.currentThread().getId());
	}

}
