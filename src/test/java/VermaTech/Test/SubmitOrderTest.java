package VermaTech.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import VermaTech.PageObject.CartPage;
import VermaTech.PageObject.CheckOutPage;
import VermaTech.PageObject.ConfirmationPage;
import VermaTech.PageObject.LandingPage;
import VermaTech.PageObject.OrderPage;
import VermaTech.PageObject.ProductCatalogue;
import VermaTech.TestComponents.BaseTest;
import VermaTech.TestComponents.Retry;

public class SubmitOrderTest extends BaseTest {

	String productName = "ZARA COAT 3";

	@Test(dataProvider = "getData", groups = { "Purchase" }, retryAnalyzer = Retry.class)
	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {

		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartPage.goToCheckOut();

		checkOutPage.selectCountry("India");
		ConfirmationPage confirmationPage = checkOutPage.submitOrder("test");
		String confMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confMessage.equalsIgnoreCase("Thankyou for the order."));

	}

	@Test(dependsOnMethods = { "submitOrder" }, retryAnalyzer = Retry.class)
	public void orderHistoryTest() {
		ProductCatalogue productCatalogue = landingPage.loginApplication("niranjantest@gmail.com", "Test@@12345");
		OrderPage orderPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(orderPage.verifyOrdertDisplay(productName));
	}

	

	// Data provider sol - 1

	@DataProvider
	public Object[][] getData() throws IOException {

		List<HashMap<String, String>> data = getJsonDataToMap("./src//test//java//VermaTech//Data//PurchaseOrder.json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };

	}

	// Data provider sol - 2

	/*
	 * @DataProvider public Object[][] getData() {
	 * 
	 * HashMap<String, String> map = new HashMap<String, String>(); map.put("email",
	 * "niranjantest22@gmail.com"); map.put("password", "Test@12345");
	 * map.put("productName", "ZARA COAT 3");
	 * 
	 * HashMap<String, String> map1 = new HashMap<String, String>();
	 * map1.put("email", "maheshtest1@gmail.com"); map1.put("password",
	 * "Test@12345"); map1.put("productName", "ADIDAS ORIGINAL");
	 * 
	 * return new Object[][] { { map }, { map1 } };
	 * 
	 * }
	 */

	// Data provider sol - 3
	/*
	 * @DataProvider public Object[][] getData() {
	 *
	 * 
	 * return new Object [][]
	 * {{"niranjantest22@gmail.com","Test@12345","ZARA COAT 3"},{
	 * "harishtest1@gmail.com","Test@12345", "IPHONE 13 PRO"}};
	 * 
	 * }
	 */
}
