package packagename.AmazonProject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BaseClass {

	public static WebDriver driver;

	@BeforeMethod

	public void launchBrowser() {

		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.Amazon.in");
		
		driver.navigate().refresh();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));  // ImplicitWait 
		

	}

	
	@AfterMethod

	public void quitBrowser() {

		driver.quit();
	}

}
