package test;
/*
 *  1. Launch Chrome Browser
 *  2. Launch URL https://www.amazon.in
 *  3. Locate all the header menu options and get the count
 *  4. Click on each header menu and check the page URL
 *  5. Assert if the page URL is same as the 'href' attribute of the header menu
 *  6. Close the browser.
 */

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.Base;
import pageObjects.AmazonHomePage;

public class TestCase_13 extends Base {
	AmazonHomePage home;
	
	@BeforeClass 
	public void preTest() {
		home =new AmazonHomePage(driver);
	}
	
	@Test
	public void test13() throws InterruptedException {
		home.validateHeaderUrls();
	}
}
