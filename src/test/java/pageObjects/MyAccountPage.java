package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{

	public MyAccountPage(WebDriver driver) 
	{
		super(driver);
	}

	@FindBy(xpath = "//h2[text() = 'My Account']")
	WebElement msgHeaderMyAccountPage;
	
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement linkLogout;
	
	public boolean isMyAccountPageExist()
	{
		try
		{
		return (msgHeaderMyAccountPage.isDisplayed());
		}
		catch (Exception e)
		{
			return false;
		}
	}
	
	public void click_Logout()
	{
		linkLogout.click();
	}
}
