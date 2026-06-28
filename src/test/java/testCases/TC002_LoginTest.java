package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass{
	
	@Test (groups = {"Sanity", "Master"})
	public void verify_Login()
	{
		logger.info("****** Starting TC002_LoginTest *******");
		
		try
		{
		//HomePage
		HomePage hp = new HomePage(driver);
		hp.click_myAccountOption();
		hp.click_loginOption();
		
		//LoginPage
		LoginPage lp = new LoginPage(driver);
		lp.enterEmail(prop.getProperty("email"));
		lp.enterPassword(prop.getProperty("password"));
		lp.clickLoginBtn();
		
		//MyAccountPage
		MyAccountPage myacc= new MyAccountPage(driver);
		boolean targetPage = myacc.isMyAccountPageExist();
		
		Assert.assertTrue(targetPage);    // or Assert.assertEquals(targetPage, true, "Login Failed");
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("****** Finished TC002_LoginTest *******");
	}

}
