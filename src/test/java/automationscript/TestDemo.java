package automationscript;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class TestDemo extends BaseClass {
	
	//WebDriver driver;
	
	@Test(priority=1)
	public void formTiles() {
		//driver=new EdgeDriver();
        
		driver.get("https://letcode.in/forms#google_vignette");
		
        WebElement firstName=driver.findElement(By.xpath("//input[@id='firstname']"));
		
		firstName.sendKeys("anjana");
		
		WebElement lastname=driver.findElement(By.xpath("//input[@id='lasttname']"));
		
		lastname.sendKeys("nair");
		
		WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
		
		email.clear();
		
		email.sendKeys("anj1@gmail.com");
		
		WebElement countryCodeDropdown =driver.findElement(By.xpath("(//select)[1]"));
		
		Select select1=new Select(countryCodeDropdown);
		
		select1.selectByVisibleText("India (+91)");
		
		WebElement phoneNumber=driver.findElement(By.xpath("//input[@id='Phno']"));
		
		phoneNumber.sendKeys("9469620517");
		
		WebElement addressLine1=driver.findElement(By.xpath("//input[@id='Addl1']"));
		
		addressLine1.sendKeys("Gandhi nagar,near ak hospital");
		
		WebElement addressLine2=driver.findElement(By.xpath("//input[@id='Addl2']"));
		
		addressLine2.sendKeys("12A,NK apartments,trivandrum");
		
		WebElement state=driver.findElement(By.id("state"));
		
		state.sendKeys("Kerala");
		
		WebElement postalCode=driver.findElement(By.id("postalcode"));
		
		postalCode.sendKeys("695004");
		
		WebElement countryDropdown =driver.findElement(By.xpath("(//select)[2]"));
		
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		//wait.until(ExpectedConditions.elementToBeClickable(countryDropdown)).click();
		
		Select select2=new Select(countryDropdown);
		
		select2.selectByValue("India");
		
		WebElement calendar=driver.findElement(By.xpath("//input[@id='Date']"));
		
		calendar.sendKeys("12-02-1997");
		
		WebElement genderRadioButton=driver.findElement(By.id("female"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].click();", genderRadioButton);

		Boolean IsgenderRadioButtonSelected=genderRadioButton.isSelected();
		
		WebElement checkbox=driver.findElement(By.xpath("//input[@type='checkbox']"));
		
		js.executeScript("window.scrollBy(0,200)");
		
		checkbox.click();
		
		Boolean isCheckboxSelected=checkbox.isSelected();
		
		WebElement submitButton=driver.findElement(By.xpath("//input[@type='submit']"));
		
		submitButton.click();
		
	
	}
	
	@Test(priority=2)
    public void CalendarTile() throws IOException {
		
		//driver.navigate().back();
		
		driver.navigate().to("https://letcode.in/test");
		
		WebElement calendarTile=driver.findElement(By.xpath("//a[@href='/calendar']"));
		
        JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("window.scrollBy(0,1000)");
		
		js.executeScript("arguments[0].click();", calendarTile);
		
		WebElement datepicker=driver.findElement(By.xpath("//input[@id='birthday']"));
		
		datepicker.sendKeys("12-12-2005");	
		
		File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

		File destination = new File("C:\\Users\\Dr Venugopal\\OneDrive\\Documents\\screenshots\\screenshots.png");
		            
		FileHandler.copy(src, destination);
		 
		System.out.println("Screenshot captured successfully!");
		
	
		
        }
	
	
	@Test(priority=3)
	public void windowTile() {
		
		driver.navigate().back();
		
		WebElement windowTitleLocating=driver.findElement(By.xpath("//a[@href='/window']"));
		
        JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("window.scrollBy(0,-600)");

		windowTitleLocating.click();
		
		WebElement openHomePageButton=driver.findElement(By.xpath("//button[@id='home']"));
		
		openHomePageButton.click();
		
		Set<String> windowHandles1=driver.getWindowHandles();
		
		Iterator<String> iterator=windowHandles1.iterator();
		
		String parentWindow=iterator.next();
		
		String childWindow=iterator.next();
		
		driver.switchTo().window(childWindow);
		
		String titleOfChildWindow=driver.getTitle();
		
		System.out.println(titleOfChildWindow);
		
		driver.close();
		
		driver.switchTo().window(parentWindow);
		
		driver.quit();
		
		driver = new EdgeDriver();
		
		driver.get("https://letcode.in/test");
		
		driver.manage().window().maximize();
		
		WebElement windowTitleLocating2=driver.findElement(By.xpath("//a[@href='/window']"));
		
		JavascriptExecutor js2 = (JavascriptExecutor) driver;
		
		js2.executeScript("window.scrollBy(0,200)");
		
		js2.executeScript("arguments[0].click();", windowTitleLocating2);
				
		WebElement multipleWindowButton=driver.findElement(By.xpath("//button[@id='multi']"));
		
		multipleWindowButton.click();
		
		Set<String> windowHandles2=driver.getWindowHandles();
		
		for(String handle : windowHandles2) {
		    driver.switchTo().window(handle);
		    System.out.println(driver.getTitle());
		    
		    }
		    

	     
	}
	
	
	
	
		

}

