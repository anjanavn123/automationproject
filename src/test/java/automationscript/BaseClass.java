package automationscript;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class BaseClass {
	WebDriver driver;
	
	@Parameters ("browser")
	@Test
	
	public void launchBrowser(String browserName) {
		
       if (browserName.equalsIgnoreCase("chrome")) {
    	   driver = new ChromeDriver ();
	   }else if(browserName.equalsIgnoreCase("firefox")) {
			
		   driver=new FirefoxDriver();
	   }else if (browserName.equalsIgnoreCase("edge")) {
			
		   driver = new EdgeDriver();
		}
       
		driver.get("https://letcode.in/test");
		
		driver.manage().window().maximize();
		
		System.out.println("Test Running on :" + browserName);
		
		//driver.quit();
		
	}	
	
	
	
	
}
