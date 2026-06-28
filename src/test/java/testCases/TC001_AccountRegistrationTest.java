package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{		

		@Test (groups = {"Regression", "Master"})
		public void verify_account_registration()
		{
			logger.info("****** Starting TC001_AccountRegistrationTest *******");
			
			try
			{
			HomePage hp = new HomePage(driver);
			hp.click_myAccountOption();
		    logger.info("Clicked on MyAccount Option.. ");
			
			hp.click_registerOption();
			logger.info("Clicked on Register Option.. ");
			
			AccountRegistrationPage regPage = new AccountRegistrationPage(driver);
			
			logger.info("Providing Customer Details....");
			regPage.setFirstName(randomString().toUpperCase());
			regPage.setLastName(randomString().toUpperCase());
			regPage.setEmail(randomString() + "@gmail.com");
			regPage.setTelephone(randomNumber());
			
			String password = randomAlphaNumeric();
			
			regPage.setPassword(password);
			regPage.setConfirmPassword(password);
			
			regPage.setPrivacyPolicy();
			regPage.clickContinueBtn();
			
			logger.info("Validating Expected Message.. ");
			String confmsg = regPage.getConfirmationMsg();
			Assert.assertEquals(confmsg, "Your Account Has Been Created!");
			}
			catch(Exception e)
			{
				logger.error("Test Failed....");  // If we want we can write Multiple Logger Message in the similar way or else no need. 
				logger.debug("Debug Logs....");
				Assert.fail();
			}
			
			logger.info("****** Finished TC001_AccountRegistrationTest *******");
		}
		

	}


