package com.utils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.PageObjects.PageObjectManager;

public class TestContextSetup {

	public WebDriver driver;
	public String landingPageproductName;
	public PageObjectManager pageObjectManager;
	public TestBase testBase;
	public GenericUtils genericUtils;
	
	public TestContextSetup() throws IOException {
		testBase = new TestBase();
		driver = testBase.WebDriver();
		pageObjectManager = new PageObjectManager(testBase.driver);
		genericUtils = new GenericUtils(testBase.driver);
	}
	
}
