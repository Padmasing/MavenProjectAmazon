package packagename.AmazonProject;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;
	
	

	// step no-3 (creating a constructor to initialise the elements)

	public LoginPage(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}

	
	
	// step no-1 (locating components using @FindBy)

	@FindBy(id = "ap_email_login")

	WebElement mobiletextfield;

	// step no-2 (creating separate method for each component to perform its action)

	public void enterMobileNumber() {

		mobiletextfield.sendKeys("9561626419");

	}

	
	
	
	// step no-1 (locating components using @FindBy)

	@FindBy(id = "continue")

	WebElement continuebutton;

	// step no-2 (creating separate method for each component to perform its action)

	public void clickingOnContinueButton() {

		continuebutton.click();
	}
	
	
	

	// step no-1 (locating components using @FindBy)

	@FindBy(name = "password")

	WebElement passwordtextfield;

	// step no-2 (creating separate method for each component to perform its action)

	public void enterPassword() {

		passwordtextfield.sendKeys("Nawale@123");
	}
	
	
	

	// step no-1 (locating components using @FindBy)

	@FindBy(id = "signInSubmit")
	
	WebElement signinbutton1;

	// step no-2 (creating separate method for each component to perform its action)

	public void clickingOnsigninbutton1() {

		signinbutton1.click();
	}

}
