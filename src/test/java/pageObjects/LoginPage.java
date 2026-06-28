package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver) 
	{
		super(driver);
	}
	
	@FindBy(xpath = "//input[@id = 'input-email']")
	WebElement txtBoxEmailAddress;
	
	@FindBy(xpath = "//input[@id = 'input-password']")
	WebElement txtBoxPassword;
	
	@FindBy(xpath = "//input[@value = 'Login']")
	WebElement btnLogin;
	
	public void enterEmail(String email)
	{
		txtBoxEmailAddress.sendKeys(email);
	}
	
	public void enterPassword(String pwd)
	{
		txtBoxPassword.sendKeys(pwd);
	}
	
	public void clickLoginBtn()
	{
		btnLogin.click(); 
	}

}
