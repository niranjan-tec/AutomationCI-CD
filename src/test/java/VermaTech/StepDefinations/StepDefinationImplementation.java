package VermaTech.StepDefinations;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import VermaTech.PageObject.CartPage;
import VermaTech.PageObject.CheckOutPage;
import VermaTech.PageObject.ConfirmationPage;
import VermaTech.PageObject.LandingPage;
import VermaTech.PageObject.ProductCatalogue;
import VermaTech.TestComponents.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinationImplementation extends BaseTest {

	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public ConfirmationPage confirmationPage;

	@Given("I landed on Ecommerce Page")
	public void i_landed_on_ecommerce_page() throws IOException {
		landingPage = launchApplication();
	}

	@Given("^Logged in with username (.+) and Password (.+)$")
	public void logged_with_username_and_password(String username, String password) {

		productCatalogue = landingPage.loginApplication(username, password);

	}

	@When("^I add product (.+) to Cart$")
	public void i_add_product_to_cart(String productName) {

		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
	}

	@And("^Checkout (.+) and submit the order$")
	public void checkout_and_submit_the_order(String productName) throws InterruptedException {

		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartPage.goToCheckOut();
		checkOutPage.selectCountry("India");
		confirmationPage = checkOutPage.submitOrder("test");

	}

	@Then("{string} message is displayed on ConfirmationPage")
	public void message_displayed_ConfirmationPage(String string) {

		// confirmationPage = checkOutPage.submitOrder("test");
		String confMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confMessage.equalsIgnoreCase(string));
		driver.close();

	}
	
	@Then("{string} message is displayed")
	public void message_is_displayed(String errMesg) {
	    Assert.assertEquals(errMesg, landingPage.getErrorMessage());
	    driver.quit();
	}


}
