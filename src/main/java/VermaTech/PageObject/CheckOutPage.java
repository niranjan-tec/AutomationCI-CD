package VermaTech.PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import VermaTech.AbstractComponent.AbstractComponent;

public class CheckOutPage extends AbstractComponent {

	WebDriver driver;

	public CheckOutPage(WebDriver driver) {
		super(driver);

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".action__submit")
	WebElement submitBtn;
	@FindBy(xpath = "//a[normalize-space()='Place Order']")
	WebElement placeOrderBtn;

	@FindBy(css = "input[placeholder='Select Country']")
	WebElement country;

	@FindBy(xpath = "(//button[contains(@class,'ta-item')])[2]")
	WebElement selectCountry;

	@FindBy(xpath = "//input[@name='coupon']")
	WebElement couponTxtField;

	@FindBy(css = ".hero-primary")
	WebElement confMessage;

	By results = By.cssSelector(".ta-results");

	public void selectCountry(String countryName) throws InterruptedException {

		Actions a = new Actions(driver);
		waitForElementToAppear(By.cssSelector("input[placeholder='Select Country']"));
		a.sendKeys(country, countryName).build().perform();
		waitForElementToAppear(By.cssSelector(".ta-results"));
		selectCountry.click();

	}

	public ConfirmationPage submitOrder(String enterCoupon) {
		scrollToElement(couponTxtField);
		couponTxtField.sendKeys(enterCoupon);
		submitBtn.click();
		System.out.println("Confirm Message : " + confMessage.getText());
		return new ConfirmationPage(driver);

	}

}
