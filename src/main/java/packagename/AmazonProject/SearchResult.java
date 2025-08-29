package packagename.AmazonProject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchResult {
	
	WebDriver driver;
	
	// step no-3 (creating a constructor to initialise the elements)
	
	public SearchResult(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	
	// step no-1 (locating components using @FindBy)
	
	@FindBy(xpath="//a[@class='a-link-normal s-no-outline']")
	
	List<WebElement> listofshoes;
	
	
	
	// step no-2 (creating separate method for each component to perform its action)
	
	public void clickingOnFirstProduct() {
		
		listofshoes.get(0).click();
	}

}
