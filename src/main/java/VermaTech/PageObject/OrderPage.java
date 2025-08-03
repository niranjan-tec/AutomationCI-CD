package VermaTech.PageObject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import VermaTech.AbstractComponent.AbstractComponent;

public class OrderPage extends AbstractComponent {

	WebDriver driver;

	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "tr td:nth-child(3)")
	List<WebElement> productNames;

	@FindBy(xpath = "//button[text()='Checkout']")
	WebElement checkOutBtn;

	public Boolean verifyOrdertDisplay(String productName) {

		Boolean match = productNames.stream().anyMatch(cartProduct -> cartProduct.getText().equals(productName));
		return match;

	}



}
