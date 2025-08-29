package packagename.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;

public class Testcase1_LoginToAmazonwithValidCredentials extends BaseClass {

	@Test

	public void LoginToAmazon_withValidCredentials() throws InterruptedException {

		HomePage hp = new HomePage(driver);
		
		hp.hoverOver_AcountAndLists(driver);
		
	    hp.clickingOnSignInButton();
	    
	    
	    
	    LoginPage lp = new LoginPage(driver);
	    
	    lp.enterMobileNumber();
	    
	    lp.clickingOnContinueButton();
	    
	    lp.enterPassword();
	    
	    lp.clickingOnsigninbutton1();
	    
	    
	}

}
