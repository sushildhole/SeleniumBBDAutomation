package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {
	
	public WebDriver driver;
	
	//constructor to initialize and get webdriver
	public LandingPage(WebDriver driver) {
		this.driver = driver;
	}
	 
	// Page Locators 
	By search = By.xpath("//input[@type='search']");
	By productName = By.cssSelector("h4.product-name");
	By topDeals = By.linkText("Top Deals");
	
	
	//Page Actions methods
	public void searchItem(String name) {
		driver.findElement(search).sendKeys(name);
	}
	
	public String getSearchText() {
		return driver.findElement(search).getText();
	}
	
	public String getProductName() throws InterruptedException {
		
		Thread.sleep(2000);
		return driver.findElement(productName).getText();
	}
	
	public void selectTopDealsPage() {
		driver.findElement(topDeals).click();
	}
	
	
	
	

}
