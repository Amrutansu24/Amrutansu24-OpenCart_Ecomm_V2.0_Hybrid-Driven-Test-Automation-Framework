package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

/*Data is valid  - login success - test pass  - logout
	               login failed - test fail

Data is invalid - login success - test fail  - logout
	              login failed - test pass
*/

public class TC003_LoginDataDrivenTest extends BaseClass{

	@Test(dataProvider = "LoginData", dataProviderClass= DataProviders.class , groups = "DataDriven") // Getting Data Provider from different class, So we have to provide these two Parameters.
	public void verify_LoginDataDrivenTest(String email, String pwd, String expresult) throws InterruptedException
	{
		logger.info( " ************* Starting TC003_LoginDataDrivenTest ************* " );
		
		try
		{
		//HomePage
		HomePage hp = new HomePage(driver);
		hp.click_myAccountOption();
		hp.click_loginOption();
		
		//LoginPage
		LoginPage lp = new LoginPage(driver);
		lp.enterEmail(email);
		lp.enterPassword(pwd);
		lp.clickLoginBtn();
		
		//MyAccountPage
		MyAccountPage myacc= new MyAccountPage(driver);
		boolean targetPage = myacc.isMyAccountPageExist();
		
		if(expresult.equalsIgnoreCase("Valid"))     //If Data is valid                (This "Valid" is fetching from Excel Sheet Result Column)
		{
			if(targetPage==true)                    //login success              (Our target page is My Account Page, which we have landed only after Successful login)
			{
				myacc.click_Logout();               //logout
				Assert.assertTrue(true);            //test pass		
			}
			else
			{
				Assert.assertTrue(false);         	//login failed - So, test failed
			}
		}	
		
		if(expresult.equalsIgnoreCase("Invalid"))    //If Data is invalid
		{
			if(targetPage==true)                    //login success
			{
				myacc.click_Logout();               //logout
				Assert.assertTrue(false);           //test fail				
			}
			else
			{
				Assert.assertTrue(true);            //login failed - test pass    (If the targetPage is false, then only else block will execute)
			}
		}
										// catch block executes only when an exception occurs inside the try block.
		}catch(Exception e)				// catch block Catches any exception that occurs inside the try block
		{
			System.out.println("Exception occurred");
		    e.printStackTrace();			// Prints the complete exception details for debugging purposes and stack trace in the Console
		    Assert.fail("Exception: " + e.getMessage());	// Marks the test as FAILED in TestNG and displays the actual exception message
		}				// Assert.fail() explicitly marks the TestNG test case as failed while displaying the exception message so that the root cause can be easily identified."
		Thread.sleep(3000);             // Provided 3 Seconds so that we can wait after logout and see the execution, and then start with another test data from excel sheet.
		logger.info( " ************* Finished TC003_LoginDataDrivenTest ************* " );
	}
	
}
