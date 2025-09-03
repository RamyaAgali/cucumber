package stepdefinitions;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.PageObjects.LandingPage;
import com.PageObjects.OffersPage;
import com.PageObjects.PageObjectManager;
import com.utils.TestContextSetup;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class OfeersPagestepdefinition {
	
	public String offerPageProductName;
	
	TestContextSetup testContextSetup;
	PageObjectManager pageObjectManager;
	//single responsibility principle
	//loosely coupled
	//factory design pattern which is responsible for creating the objects for all the pageobjects
	public OfeersPagestepdefinition(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
	}
	
	//@Then("User searched for {string} Shortname in offers page")
	//using scenario outline concept , dynamic step
//	@Then("^User searched for (.+) Shortname in offers page$")
//	public void user_go_and_search_for_same_shortname_in_offers_page_to_check_if_product_exist(String shortName) throws InterruptedException {
//		//offerpage->enter->grab text
//		//dependency injection in cucumber, when we break down into different stepdefinition files it will run into null pointer exception so to solve this we have to go with dependency injection by adding Cucumber JVM: PicoContainer dependency , or it can be done by introducing spring framework
//		//we have to create a seperate package where we can have utils like this and create a class where we have to say what all the variables we want to share with other classes, and in that particular class we have to pass the object of the util package class in the constructor 
//		//SRP
//		swithToOffersPage();	
//		//PageObjects, factory method
//		
//		OffersPage offersPage = testContextSetup.pageObjectManager.getOffersPage();
//		offersPage.searchItem(shortName);
//		Thread.sleep(2000);
//		offerPageProductName = offersPage.getProductName();
//
//	}
	@Then("^User searched for (.+) Shortname in offers page$")
	public void user_go_and_search_for_same_shortname_in_offers_page_to_check_if_product_exist(String shortName) throws InterruptedException {
	    swithToOffersPage();    
	    OffersPage offersPage = testContextSetup.pageObjectManager.getOffersPage();
	    offersPage.searchItem(shortName);

	    WebDriverWait wait = new WebDriverWait(testContextSetup.driver, Duration.ofSeconds(5));
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("tr td:nth-child(1)")));

	    offerPageProductName = offersPage.getProductName();
	    System.out.println("Extracted product name from offers page: " + offerPageProductName);
	}

	
	public void swithToOffersPage() {
		//if switched to offers page -> skip below part
		if(testContextSetup.driver.getCurrentUrl().equalsIgnoreCase("https://rahulshettyacademy.com/seleniumPractise/#/offers")) {
			
		}else {
			//using pageobjects, factory method
			LandingPage landingPage = testContextSetup.pageObjectManager.getLandingPage();
			landingPage.selectTopDeals();
			testContextSetup.genericUtils.switchToChildWindow();
		}
		
	}
	
	@Then("validate product name in offers page matches with Landing page")
	public void validate_product_name_in_offers_page_matches_with_landing_page() {
	    // Write code here that turns the phrase above into concrete actions
		Assert.assertEquals(offerPageProductName, testContextSetup.landingPageproductName);
	}
//	@Then("validate product name in offers page matches with Landing page")
//	public void validate_product_name_in_offers_page_matches_with_landing_page() {
//	    if (offerPageProductName.equals("No data")) {
//	        System.out.println("Product not listed in offers page, skipping validation.");
//	    } else {
//	        Assert.assertEquals(offerPageProductName, testContextSetup.landingPageproductName);
//	    }
//	}


}
