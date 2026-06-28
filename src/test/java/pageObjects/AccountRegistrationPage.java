package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{
	//1st Constructor  (This will initiate the driver) And As we know Constructor name should be same as Class Name.
	public AccountRegistrationPage(WebDriver driver)  		// Here we are recieving the driver that is passed in LoginPage lp = new LoginPage(driver); in testLogin() method from the Test Case -> LoginTest Class.
	{
		super(driver);		// And assigning the driver here (To the Page Object Class driver) Using this driver to talk to action methods.
	}

	//2nd Locators
	@FindBy(xpath = "//input[@id = 'input-firstname']")
	WebElement txtBoxFirstName;
	
	@FindBy(xpath = "//input[@id = 'input-lastname']")
	WebElement txtBoxLastName;
	
	@FindBy(xpath = "//input[@id = 'input-email']")
	WebElement txtBoxEmail;
	
	@FindBy(xpath = "//input[@id = 'input-telephone']")
	WebElement txtBoxTelephone;
	
	@FindBy(xpath = "//input[@id = 'input-password']")
	WebElement txtBoxPassword;
	
	@FindBy(xpath = "//input[@id = 'input-confirm']")
	WebElement txtBoxConfirmPassword;
	
	@FindBy(xpath = "//input[@name = 'agree']")
	WebElement checkBoxPrivacyPolicy;
	
	@FindBy(xpath = "//input[@value = 'Continue']")
	WebElement btnContinue;
	
	@FindBy(xpath = "//h1[contains(text(), 'Your Account Has Been Created!')]")
	WebElement msgConfirmation;
	
	//3rd Action Methods
	public void setFirstName(String fname)		// I am getting the fname Parameter from the testCase.
	{
		txtBoxFirstName.sendKeys(fname);		// Get the textbox field and Pass the "fname" value.
	}
	
	public void setLastName(String lname)
	{
		txtBoxLastName.sendKeys(lname);
	}
	
	public void setEmail(String email)
	{
		txtBoxEmail.sendKeys(email);
	}
	
	public void setTelephone(String tel)
	{
		txtBoxTelephone.sendKeys(tel);
	}
	
	public void setPassword(String pwd)
	{
		txtBoxPassword.sendKeys(pwd);
	}
	
	public void setConfirmPassword(String pwd)
	{
		txtBoxConfirmPassword.sendKeys(pwd);
	}
	
	public void setPrivacyPolicy()
	{
		checkBoxPrivacyPolicy.click();
	}
	
	public void clickContinueBtn()
	{
		btnContinue.click();
	}
	
	public String getConfirmationMsg()
	{
		try {
			return(msgConfirmation.getText());
		}
		catch (Exception e)
		{
			return(e.getMessage());
		}
		
	}

}
