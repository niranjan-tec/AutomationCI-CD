package VermaTech.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import VermaTech.AbstractComponent.AbstractComponent;

public class ConfirmationPage extends AbstractComponent {
	WebDriver driver;

	public ConfirmationPage(WebDriver driver) {
		super(driver);
		
		this.driver=driver;

		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".hero-primary")
	WebElement confMessage;

	public String getConfirmationMessage() {
		String confMsg = confMessage.getText();
		System.out.println("confMessage : " + confMessage);
		return confMsg;
	}

}
