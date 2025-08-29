package packagename.AmazonProject;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchAProduct {
	
	WebDriver driver;
	
	// step no-3 (creating a constructor to initialise the elements)
	
	public SearchAProduct(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	
	// step no-1 (locating components using @FindBy)
	
	@FindBy(id="twotabsearchtextbox")
	
	WebElement searchtextfield;
	
	// step no-2 (creating separate method for each component to perform its action)
	
	public void searchingAproduct() {
		
		searchtextfield.sendKeys("Shoe" + Keys.ENTER);
	}

}
