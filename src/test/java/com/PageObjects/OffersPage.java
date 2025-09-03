package com.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OffersPage {
WebDriver driver;
	
	private By Search = By.xpath("//input[@type='search']");
	private By ProductName = By.cssSelector("tr td:nth-child(1)");


	public OffersPage(WebDriver driver) {
		this.driver = driver;
	}
	public void searchItem(String name) {
		driver.findElement(Search).sendKeys(name);
	}
//	public void searchItem(String shortName) {
//	    WebElement searchBox = driver.findElement(By.cssSelector("input.search-keyword"));
//	    searchBox.clear();
//	    searchBox.sendKeys(shortName);
//	}

	public void searchText() {
		driver.findElement(Search).getText();
	}
	public String getProductName() {
		return driver.findElement(ProductName).getText();
	}
}
