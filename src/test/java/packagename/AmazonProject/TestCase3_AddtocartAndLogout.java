package packagename.AmazonProject;

import org.testng.annotations.Test;

public class TestCase3_AddtocartAndLogout extends BaseClass {
	
	@Test
	
	public void TestCase3_AddtocartAndLogout() throws InterruptedException {
		
		HomePage hp = new HomePage(driver);

		hp.hoverOver_AcountAndLists(driver);

		hp.clickingOnSignInButton();
		
		Thread.sleep(2000);
		
		
		
        LoginPage lp = new LoginPage(driver);
	    
	    lp.enterMobileNumber();
	    
	    lp.clickingOnContinueButton();
	    
	    lp.enterPassword();
	    
	    lp.clickingOnsigninbutton1();
	    
	    Thread.sleep(2000);
		
	    
	    
		
		SearchAProduct sp = new SearchAProduct(driver);

		sp.searchingAproduct();
		
		  Thread.sleep(2000);
		
		
		
		  
		  
		SearchResult sr = new SearchResult(driver);
		
		sr.clickingOnFirstProduct();
		
		
		
		
		ProductPage pp = new ProductPage(driver);
		
		pp.addingToCart();
		
		
		
	}

}
