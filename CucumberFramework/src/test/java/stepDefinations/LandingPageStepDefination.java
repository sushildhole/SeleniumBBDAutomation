package stepDefinations;

import java.util.*;

//import javax.swing.text.html.HTMLDocument.Iterator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import utils.TestContextSetup;



public class LandingPageStepDefination {
	
	//public WebDriver driver;
	//public String landingPageProductName;
	//public String offerPageProductName;
	TestContextSetup testContextSetup;
	
	public LandingPageStepDefination(TestContextSetup testContextSetup) {
		
		this.testContextSetup = testContextSetup;
		
	}
	
@Given("User is on GreenCart landing Page")
public void user_is_on_green_cart_landing_page() {
	
//	System.setProperty("webdriver.chrome.driver", "C:\\Users\\Sushil\\Downloads\\selenium\\chromedriver-win64\\chromedriver.exe");
//
//	testContextSetup.driver = new ChromeDriver();
//	testContextSetup.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	

} 


@When("user searched with Shortname {string} and extracted actual name of product")
public void user_searched_with_shortname_and_extracted_actual_name_of_product(String shortName) throws InterruptedException {
	
	//LandingPage landingPage = new LandingPage(testContextSetup.driver);
	
	LandingPage landingPage = testContextSetup.pageObjectManager.getlandingPage();
	landingPage.searchItem(shortName);
	
	Thread.sleep(2000);
	testContextSetup.landingPageProductName = landingPage.getProductName().split("-")[0].trim();
	System.out.println(testContextSetup.landingPageProductName + " Extracted Product name from Home Page ");
	
// Old code before POM
//	testContextSetup.driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortName);
//	Thread.sleep(2000);
//	testContextSetup.landingPageProductName = testContextSetup.driver.findElement(By.cssSelector("h4.product-name")).getText().split("-")[0].trim();
//	System.out.println(testContextSetup.landingPageProductName + " Extracted Product name from Home Page ");
	
}


//
//@Then("user searched for {string} Shortname in offers page to check if product exists")
//public void user_searched_for_shortname_in_offers_page_to_check_if_product_exists(String shortName) throws InterruptedException {
//	
//	driver.findElement(By.linkText("Top Deals")).click();
//	// Getting all window handled opened by driver during automation
//	Set<String> s1 = driver.getWindowHandles();
//	Iterator<String> i1 = s1.iterator();
//	String parentWindow = i1.next();
//	String childWindow = i1.next();
//	
//	driver.switchTo().window(childWindow);
//	
//	driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortName);
//	Thread.sleep(2000);
//	offerPageProductName = driver.findElement(By.cssSelector("tr td:nth-child(1)")).getText();
//	
//		
//	
//
//}
//
//@Then("validate prodcut name in offers page matches with landing page")
//public void validate_prodcut_name_in_offers_page_matches_with_landing_page() throws InterruptedException {
//	Thread.sleep(2000);
//	Assert.assertEquals(offerPageProductName, landingPageProductName);
//	
//	
//	
//
//}


}
