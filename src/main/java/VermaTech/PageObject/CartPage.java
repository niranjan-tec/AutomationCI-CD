package VermaTech.PageObject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import VermaTech.AbstractComponent.AbstractComponent;

public class CartPage extends AbstractComponent {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".cartSection h3")
	List<WebElement> cartsProducts;

	@FindBy(xpath = "//button[text()='Checkout']")
	WebElement checkOutBtn;

	public Boolean verifyProductDisplay(String productName) {

		Boolean match = cartsProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equals(productName));
		return match;

	}

	public CheckOutPage goToCheckOut() {

		checkOutBtn.click();
		return new CheckOutPage(driver);

	}

}
