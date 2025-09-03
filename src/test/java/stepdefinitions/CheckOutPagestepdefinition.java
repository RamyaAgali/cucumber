package stepdefinitions;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.PageObjects.CheckOutPage;
import com.PageObjects.LandingPage;
import com.utils.TestContextSetup;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CheckOutPagestepdefinition {
	public WebDriver driver;
	public String landingPageproductName;
	public String offerPageProductName;
	TestContextSetup testContextSetup;
	public CheckOutPage checkOutage;
	
	public CheckOutPagestepdefinition(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
		checkOutage = testContextSetup.pageObjectManager.getcheckOutPage();
	}
	
	
	@Then("^Verify user has ability to enter promo code and place the order$")
	public void verify_user_has_ability_to_enter_promo() {
		Assert.assertTrue(checkOutage.VerifyPromoBtn());
		Assert.assertTrue(checkOutage.VeriPlaceOrder());
	}
	@Then("^User proceeds to Checkout and validate the (.+) item in checkout page$")
	public void user_proceeds_to_checkout(String name) throws InterruptedException {
		checkOutage.CheckoutItems();
		
	}

	
}
