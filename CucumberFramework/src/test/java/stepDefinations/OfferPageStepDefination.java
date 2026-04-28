package stepDefinations;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.testng.Assert;

import io.cucumber.java.en.Then;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import pageObjects.PageObjectManager;
import utils.TestContextSetup;

public class OfferPageStepDefination {
	
	TestContextSetup testContextSetup;
	public String offerPageProductName;
	PageObjectManager pageObjectManager;
	
	
	public OfferPageStepDefination(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
	}

@Then("user searched for {string} Shortname in offers page to check if product exists")
public void user_searched_for_shortname_in_offers_page_to_check_if_product_exists(String shortName) throws InterruptedException {
	

	
	switchToOffersPage();
	
	//OffersPage offersPage = new OffersPage(testContextSetup.driver);
	OffersPage offersPage = testContextSetup.pageObjectManager.getOffersPage();
	offersPage.searchItem(shortName);
	Thread.sleep(2000);
	offerPageProductName = offersPage.getProductName();

	
//	old code before POM
//	testContextSetup.driver.findElement(By.linkText("Top Deals")).click();
//	// Getting all window handled opened by driver during automation
//	Set<String> s1 = testContextSetup.driver.getWindowHandles();
//	Iterator<String> i1 = s1.iterator();
//	String parentWindow = i1.next();
//	String childWindow = i1.next();
//	testContextSetup.driver.switchTo().window(childWindow);
	
//	testContextSetup.driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortName);
//	Thread.sleep(2000);
//	offerPageProductName = testContextSetup.driver.findElement(By.cssSelector("tr td:nth-child(1)")).getText();
	
		
	

}

public void switchToOffersPage() {
	
	//LandingPage landingPage = new LandingPage(testContextSetup.driver);
	LandingPage landingPage = testContextSetup.pageObjectManager.getlandingPage();
	landingPage.selectTopDealsPage();
	testContextSetup.genericUtils.SwitchWindowToChild();
	
	
//	testContextSetup.driver.findElement(By.linkText("Top Deals")).click();
//	// Getting all window handled opened by driver during automation
//	Set<String> s1 = testContextSetup.driver.getWindowHandles();
//	Iterator<String> i1 = s1.iterator();
//	String parentWindow = i1.next();
//	String childWindow = i1.next();
//	testContextSetup.driver.switchTo().window(childWindow);
}


@Then("validate prodcut name in offers page matches with landing page")
public void validate_prodcut_name_in_offers_page_matches_with_landing_page() throws InterruptedException {
	Thread.sleep(2000);
	Assert.assertEquals(offerPageProductName, testContextSetup.landingPageProductName);
	
	//testContextSetup.driver.quit();
	//testContextSetup.driver.close();
	
	
	

}
 

}
