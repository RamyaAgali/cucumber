package com.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.utils.TestContextSetup;


public class CheckOutPage {
	
	WebDriver driver;
	
	private By cartBag = By.cssSelector("[alt='Cart']");
	private By checkOutButton = By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]");
	private By promoBtn = By.cssSelector(".promoBtn");
	private By placeOrder = By.xpath("//button[contains(text(),'Place Order')]");
	
	public CheckOutPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void CheckoutItems() {
		driver.findElement(cartBag).click();
		driver.findElement(checkOutButton).click();
	}
	public Boolean VerifyPromoBtn() {
		return driver.findElement(promoBtn).isDisplayed();
		
	}
	public Boolean VeriPlaceOrder() {
		return driver.findElement(placeOrder).isDisplayed();
	}
}