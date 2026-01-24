package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonHomePage {
	WebDriver driver;
	
	public AmazonHomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//Objects
	// For Test case 3
	@FindBy(id="nav-cart")
	WebElement cart;
	
	// For Test case 4
	@FindBy(id="glow-ingress-line1")
	WebElement location;
	
	@FindBy(id="GLUXZipUpdateInput")
	WebElement pincode;
	
	@FindBy(id="GLUXZipUpdate")
	WebElement apply;
	
	@FindBy(id="glow-ingress-line2")
	WebElement locationPinCode;
	
	// Test case 5
	@FindBy(xpath="(//*[@data-nav-role='signin'])[1]")
	WebElement accountsAndList;
	
	@FindBy(xpath="(//*[@data-nav-role='signin'])[2]")
	WebElement signInButton;
	
	// Test case 6
	@FindBy(xpath="//*[@id='twotabsearchtextbox']")
	WebElement search;
	
	@FindBy(id="nav-search-submit-button")
	WebElement btnSearch;
	
	@FindBy(xpath="//*[@role='listitem']")
	List<WebElement> productList;
	
	// Test Case 8
	@FindBy(id="searchDropdownBox")
	WebElement dd_search;
	
	//Test Case 9
	@FindBy(className="icp-language-link")
	WebElement dd_language;
	
	@FindBy(xpath="//*[contains(@value,\"_IN\")]/following-sibling::i")
	List<WebElement> cb_languages;
	
	@FindBy(xpath="//*[contains(@value,\"_IN\")]")
	List<WebElement> lbl_languages;
	
	@FindBy(className="a-button-input")
	WebElement btnSaveLanguageChanges;
	
	@FindBy(tagName="html")
	WebElement html_tag;
	
	// Test Case 10
	@FindBy(xpath="//*[text()='Limited time deal'][@class='a-badge-text']")
	List<WebElement> badge_LimitedTimeDeal;
	
	@FindBy(xpath="//*[text()='Limited time deal'][@class='a-badge-text']/ancestor::div[6]/div[1]/a/h2/span")
	List<WebElement> lbl_limitedTimeDealProduct;
	
	//Test Case 11
	@FindBy(xpath="//*[@class='navFooterDescItem']/a")
	List<WebElement> footersLists;
	
	// Test Case 12
	
	@FindBy(xpath="//*[contains(@cel_widget_id,\"MAIN-SEARCH_RESULTS\")]")
	List<WebElement> productItemsList;
	
	@FindBy(xpath="//*[@class=\"a-icon a-icon-star-medium a-star-medium-4\"]")
	WebElement btn_FourRatings;
	
	@FindBy(xpath = "//div[contains(@class, 'nav-fill')]//a[contains(@class, 'nav-a')]")
	List<WebElement> headerList;
	
	// Action Methods
	
	//TC 3
	public void openCart() {
		cart.click();
	}

	//TC 4
	public void openLocation() {
		location.click();
	}
	
	public void applyPincode() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(pincode));
		pincode.sendKeys("400001");
		apply.click();
	}
	
	public String getLocationPinCode() {
		System.out.println(locationPinCode.getText());
		return locationPinCode.getText();
		
	}
	
	public void moveToSignInOption() {
		Actions actions=new Actions(driver);
		actions.moveToElement(accountsAndList).perform();
	}
	
	// TC5
	public void clickSignIn() throws InterruptedException {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(accountsAndList));
		signInButton.click();
		Thread.sleep(2000);
		//System.out.println(driver.getCurrentUrl());
	}
	
	public String  validateUrl() {
		String currentURL = driver.getCurrentUrl();
		String cleanURL = currentURL.split("\\?")[0];
		System.out.println(cleanURL);
		return cleanURL;
	}

	public void search(String searchText) {
		search.sendKeys(searchText);
		btnSearch.click();
		// TODO Auto-generated method stub
	}

	public void openProductDetailsFromList(int index) {
		productList.get(index).click();
		// TODO Auto-generated method stub
		
	}

	// TC 8
	public void dropDownOperations() {
		dd_search.click();
		Select select=new Select(dd_search);
		System.out.println("Count is"+select.getOptions().size());
		System.out.println("4th Options is"+select.getOptions().get(3).getText());
		select.selectByVisibleText("Electronics");
		
		// TODO Auto-generated method stub
		
	}

	public void changeLanguage(String lang) throws InterruptedException {
		dd_language.click();
		
		for(int i=0;i<=cb_languages.size()-1;i++) {
			Thread.sleep(1000);
			if(lbl_languages.get(i).getAttribute("value").contains(lang)) {
				cb_languages.get(i).click();
				btnSaveLanguageChanges.click();
				Thread.sleep(1000);
			}
		}
		// TODO Auto-generated method stub
	}
	
	public String getLanguage() throws InterruptedException {
		Thread.sleep(1000);
		return html_tag.getAttribute("lang");
	}

	public String  getLimitedTimeDealProductName() throws InterruptedException {
		Actions action=new Actions(driver);
		action.scrollToElement(badge_LimitedTimeDeal.get(0));
		Thread.sleep(1000);
		return lbl_limitedTimeDealProduct.get(0).getText();
		// TODO Auto-generated method stub
	}
	
	public void scrollToEnd() {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	}

	public void validateFooterUrls() throws InterruptedException {
		scrollToEnd();
		System.out.println("Diverts");
		Thread.sleep(1000);
		
		for(int i=0;i<footersLists.size();i++) {
			String href=footersLists.get(i).getAttribute("href");
			System.out.println(href);
			footersLists.get(i).click();
			Thread.sleep(1000);
			System.out.println(driver.getCurrentUrl());
			if(driver.getCurrentUrl().contains(href)) {
				System.out.println(i + " " + "URL Matches");
			}
			else {
				System.out.println(i + " " + "URL Not Matches");
			}
			driver.navigate().back();
		}
		
		// TODO Auto-generated method stub
		
	}

	public void setRatingFourAndUp() throws InterruptedException {
		// TODO Auto-generated method stub
		Actions action=new Actions(driver);
		action.scrollToElement(btn_FourRatings);
		btn_FourRatings.click();
		Thread.sleep(1000);
	}

	public int getProductListCount() {
		return productItemsList.size();
		// TODO Auto-generated method stub
//		return null;
	}
	
	@FindBy(xpath="//*[@role='listitem']/descendant::a[@aria-label=\"4.0 out of 5 stars, rating details\"]")
	List<WebElement> ratings_4_0;
	
	@FindBy(xpath="//*[@role='listitem']/descendant::a[@aria-label=\"4.1 out of 5 stars, rating details\"]")
	List<WebElement> ratings_4_1;
	
	@FindBy(xpath="//*[@role='listitem']/descendant::a[@aria-label=\"4.2 out of 5 stars, rating details\"]")
	List<WebElement> ratings_4_2;
	
	@FindBy(xpath="//*[@role='listitem']/descendant::a[@aria-label=\"4.3 out of 5 stars, rating details\"]")
	List<WebElement> ratings_4_3;
	
	@FindBy(xpath="//*[@role='listitem']/descendant::a[@aria-label=\"4.4 out of 5 stars, rating details\"]")
	List<WebElement> ratings_4_4;
	
	@FindBy(xpath="//*[@role='listitem']/descendant::a[@aria-label=\"4.5 out of 5 stars, rating details\"]")
	List<WebElement> ratings_4_5;
	
	@FindBy(xpath="//*[@role='listitem']/descendant::a[@aria-label=\"4.6 out of 5 stars, rating details\"]")
	List<WebElement> ratings_4_6;
	
	@FindBy(xpath="//*[@role='listitem']/descendant::a[@aria-label=\"4.7 out of 5 stars, rating details\"]")
	List<WebElement> ratings_4_7;
	
	@FindBy(xpath="//*[@role='listitem']/descendant::a[@aria-label=\"4.8 out of 5 stars, rating details\"]")
	List<WebElement> ratings_4_8;
	
	@FindBy(xpath="//*[@role='listitem']/descendant::a[@aria-label=\"4.9 out of 5 stars, rating details\"]")
	List<WebElement> ratings_4_9;
	
	@FindBy(xpath="//*[@role='listitem']/descendant::a[@aria-label=\"5.0 out of 5 stars, rating details\"]")
	List<WebElement> ratings_5_0;
	
	@FindBy(xpath="//*[@role='listitem']/descendant::a[@aria-label=\"5.1 out of 5 stars, rating details\"]")
	List<WebElement> ratings_5_1;
	
	public int getCountOfAllRating() {
		System.out.println("Count of 4.0 is"+ratings_4_0.size());
		System.out.println("Count of 4.1 is"+ratings_4_1.size());
		System.out.println("Count of 4.2 is"+ratings_4_2.size());
		System.out.println("Count of 4.3 is"+ratings_4_3.size());
		System.out.println("Count of 4.4 is"+ratings_4_4.size());
		System.out.println("Count of 4.5 is"+ratings_4_5.size());
		System.out.println("Count of 4.6 is"+ratings_4_6.size());
		System.out.println("Count of 4.7 is"+ratings_4_7.size());
		System.out.println("Count of 4.8 is"+ratings_4_8.size());
		System.out.println("Count of 4.9 is"+ratings_4_9.size());
		System.out.println("Count of 5.0 is"+ratings_5_0.size());
		System.out.println("Count of 5.1 is"+ratings_5_1.size());
		return ratings_4_0.size() + ratings_4_1.size() + ratings_4_2.size() + ratings_4_3.size() + ratings_4_4.size()
		+ ratings_4_5.size() + ratings_4_6.size() + ratings_4_7.size() + ratings_4_8.size() + ratings_4_9.size()
		+ ratings_4_9.size() + ratings_5_0.size() + ratings_5_1.size();
	}

	public void validateHeaderUrls() {
		System.out.println("Found " + headerList.size() + " header options:");
		// TODO Auto-generated method stub
		
	}
	
}
