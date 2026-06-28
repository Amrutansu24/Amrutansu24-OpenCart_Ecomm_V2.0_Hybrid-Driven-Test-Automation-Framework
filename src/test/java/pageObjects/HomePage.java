package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

//Whenever we create a  Page Object Class, It must contain 3 parts:- 1st Constructor, 2nd Locators and 3rd Action Methods.
public class HomePage extends BasePage{
	
	//1st Constructor
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	//2nd Locators
	@FindBy(xpath = "//span[contains(text(),'My Account')]")
	WebElement myAccountOption;
	
	@FindBy(xpath = "//a[text() = 'Register']")
	WebElement registerOption;
	
	@FindBy(xpath = "//a[text()='Login']")
	WebElement loginOption;
	
	//3rd Action Methods
	public void click_myAccountOption()
	{
		myAccountOption.click();
	}
	
	public void click_registerOption()
	{
		registerOption.click();
	}
	
	public void click_loginOption()
	{
		loginOption.click();
	}
	
	

}
