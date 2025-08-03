package VermaTech.Test;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import VermaTech.PageObject.CartPage;
import VermaTech.PageObject.ProductCatalogue;
import VermaTech.TestComponents.BaseTest;
import VermaTech.TestComponents.Retry;

public class ErrorValidationTest extends BaseTest {

	@Test(retryAnalyzer =Retry.class)
	public void LoginErrorValidation() {

		landingPage.loginApplication("niranjantest@gmail.com", "Test@12345123");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());

	}
	@Test(retryAnalyzer = Retry.class)
	public void ProductErrorValidation() throws IOException, InterruptedException {
		
			String productName = "ZARA COAT 3";			
			ProductCatalogue productCatalogue = landingPage.loginApplication("niranjantest1@gmail.com", "Test@123456");
			List<WebElement> products = productCatalogue.getProductList();
			productCatalogue.addProductToCart(productName);
			CartPage cartPage = productCatalogue.goToCartPage();
			Boolean match = cartPage.verifyProductDisplay("ZARA COAT 33");
			Assert.assertFalse(match);

			

		}
}
