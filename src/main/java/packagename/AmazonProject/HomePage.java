package packagename.AmazonProject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	
	WebDriver driver;
	
	// using ExplicitWait
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	
	
	// step no-3 (creating a constructor to initialise the elements)

	public HomePage(WebDriver driver) {

		PageFactory.initElements(driver, this); // using this keyword to initialise the elements of HomePage class)
	}
	
	

	// step no-1 (locating components using @FindBy)

	@FindBy(xpath = "//span[@class='nav-line-2 ']")

	WebElement acountAndlists;

	// step no-2 (creating separate method for each component to perform its action)

	public void hoverOver_AcountAndLists(WebDriver driver) {

		wait.until(ExpectedConditions.visibilityOf(acountAndlists));
		
		Actions a1 = new Actions(driver);

		a1.moveToElement(acountAndlists).perform();

	}
	
	

	// step no-1 (locating components using @FindBy)

	@FindBy(xpath = "//span[@class='nav-action-inner']")

	WebElement signinbutton;

	// step no-2 (creating separate method for each component to perform its action)

	public void clickingOnSignInButton() {
        
		wait.until(ExpectedConditions.visibilityOf(signinbutton));
		signinbutton.click();
	}

	

}
