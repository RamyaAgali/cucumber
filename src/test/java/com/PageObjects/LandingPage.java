package com.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.utils.TestContextSetup;


public class LandingPage {
	
	WebDriver driver;
	
	private By Search = By.xpath("//input[@type='search']");
	private By ProductName = By.cssSelector("h4.product-name");
	private By topDeals = By.linkText("Top Deals");
	private By increment = By.cssSelector("a.increment");
	private By addToCart = By.cssSelector(".product-action button");


	public LandingPage(WebDriver driver) {
		this.driver = driver;
	}
	public void searchItem(String name) {
		driver.findElement(Search).sendKeys(name);
	}
	public void searchText() {
		driver.findElement(Search).getText();
	}
	public String getProductName() {
		return driver.findElement(ProductName).getText();
	}
	public void selectTopDeals() {
		driver.findElement(topDeals).click();
	}
	public String getTiltleLandingPage() {
		return driver.getTitle();
	}
	public void incrementQuantity(int Quantity) {
		int i = Quantity-1;
		while(i>0) {
			i--;
		}
	}
	public void addToCart() {
		driver.findElement(ProductName).getText();
	}

}