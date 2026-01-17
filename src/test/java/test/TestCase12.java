package test;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.Base;
import pageObjects.AmazonHomePage;

/*
 * 1. Launch Chrome Browser
 * 2. Launch URL https://www.amazon.in
 * 3. Search for iPhone
 * 4. Select 4 & up rating from the "customer reviews" filter section
 * 5. Count the number of search results avaliable on the page
 * 6. Count the number on the reviews displayed on the page with the same ratings
 * 7. Add the assertion the validate whether the filter section is working properly or not
 
 */

public class TestCase12 extends Base {
	AmazonHomePage home;
	
	@BeforeClass
	public void preTest() {
		home=new AmazonHomePage(driver);
	}
	
	@Test
	public void test12() throws InterruptedException {
		home.search("iphone");
		home.setRatingFourAndUp();
		Thread.sleep(3000);
		System.out.println("Product List Count is"+home.getProductListCount());
		System.out.println("Total Count is"+home.getCountOfAllRating());
	}
	
}
