package stepdefinitions;

import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import com.PageObjects.LandingPage;
import com.utils.TestContextSetup;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
//Sinlge responsibility principle
//pageobjects
//

public class LandingPagestepdefinition {
	public WebDriver driver;
	public String landingPageproductName;
	public String offerPageProductName;
	TestContextSetup testContextSetup;
	public LandingPage landingPage;
	
	public LandingPagestepdefinition(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
		this.landingPage = testContextSetup.pageObjectManager.getLandingPage();
	}
	
	@Given("User is on GreenCart Landing Page")
	public void user_is_on_green_cart_landing_page() throws IOException {
		testContextSetup.testBase.WebDriver();
		 Assert.assertTrue(landingPage.getTiltleLandingPage().contains("GreenKart"));
	    
	}
	//@When("User searched with Shortname {string} and extracted actual name of product")
	//using dynamic scenario using scenario outline
//	@When("^User searched with Shortname (.+) and extracted actual name of product&")
//	public void user_searched_with_shortname_called_tom_and_extract_actual_name_of_product(String shortName)throws InterruptedException {
//		
//		//using pageobjects
//		LandingPage landingPage = testContextSetup.pageObjectManager.getLandingPage();
//		landingPage.searchItem(shortName);
//		Thread.sleep(2000);
//		testContextSetup.landingPageproductName = landingPage.getProductName().split("-")[0].trim();
//		System.out.println(landingPageproductName +" is extracted from the home page");
//		
//	}
	@When("^User searched with Shortname (.+) and extracted actual name of product$")
	public void user_searched_with_shortname_called_tom_and_extract_actual_name_of_product(String shortName) throws InterruptedException {
	    
	    landingPage.searchItem(shortName);
	    Thread.sleep(2000);
	    testContextSetup.landingPageproductName = landingPage.getProductName().split("-")[0].trim();
	    System.out.println(testContextSetup.landingPageproductName + " is extracted from the home page");
	}
	@When("^Added (.+) items of the selected product to cart$")
	public void Added_3_item_of_the_selected_product_to_cart(String Quantity) {
		landingPage.incrementQuantity(Integer.parseInt(Quantity));
		landingPage.addToCart();
	}

	
	
	


}
