package packagename.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

	WebDriver driver;

	// step no-3 (creating a constructor to initialise the elements)
	
	public ProductPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		
	}
	
	
	
	
	// step no-1 (locating components using @FindBy)
	
	@FindBy(id="add-to-cart-button")
	
	WebElement addtocartButton;
	
	
	
	// step no-2 (creating separate method for each component to perform its action)
	
	public void addingToCart() {
		
		addtocartButton.click();
	}
	

}
