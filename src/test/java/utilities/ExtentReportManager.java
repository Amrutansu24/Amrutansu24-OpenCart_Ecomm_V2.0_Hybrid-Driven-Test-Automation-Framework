package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

//Extent report 5.x...//version

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener {		// This is the same Listener class we are calling it as a ExtentReportManager, because this 
																// is the main class which will manage Extent Report.	
	public ExtentSparkReporter sparkReporter;		// This is responsible for UI of the Report. Like Dark Theme or Standard Theme. Look and feel of the Report.
	public ExtentReports extent;			// This will populate common information on the Report like:- Tester Name, On which Browser we are executing the Test Case, OS Name, Environment (QA/Staging/Prod) Name, Project Name, Module Name, etc.
	public ExtentTest test;			// This will Create Test Case Entries in the Report and Update Status of the Test Methods like Passed,Failed, Skipped,etc. And Attaching the Screenshot on Test Failure.
								// These are the 3 Classes  provided by Extent Report to manage
	String repName;		// repName Represents Report Name.
                                                   // This is a Utility File, No need to Confuse and remember all the things, Directly we can Copy paste this in our Project and use this File. But Understand the use of each and every line of the script.
	public void onStart(ITestContext testContext) {  	// ITestContext is a TestNG interface It contains information about the current test execution and stores in reference variable "testContext" of type ITestContext.
		
		/*SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");	// To Create Time Stamp, We have "SimpleDateFormat" Class which is a Predefined Class available in "java.text" Package. And here inside Parameter we need to specify in which format we need to generate the Time Stamp.
		Date dt=new Date();				// To Create Date we have "Date" Class which is a Predefined Class available in "java.util" Package. 
		String currentdatetimestamp=df.format(dt);
		*/											// Instead of writing the 3 lines, Directly I have written the below single line of code for Time Stamp.
		
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());	//For Time Stamp
		repName = "Test-Report-" + timeStamp + ".html";		// Report Name will start from "Test-Report-" followed by timeStamp + ".html"
		sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName);// specify location of the report, where exactly we want to generate the Report.

		sparkReporter.config().setDocumentTitle("opencart Automation Report"); // Title of report
		sparkReporter.config().setReportName("opencart Functional Testing"); // name of the report
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Application", "opencart");                   // These are the common details we will display in report.
		extent.setSystemInfo("Module", "Admin");
		extent.setSystemInfo("Sub Module", "Customers");
		extent.setSystemInfo("User Name", System.getProperty("user.name"));   // This line "System.getProperty(user.name") " will return the current user of the System (Tester's System Name)
		extent.setSystemInfo("Environemnt", "QA");
		
		String os = testContext.getCurrentXmlTest().getParameter("os");    // This line will fetch the "os" details from the current testng.xml file we are running. And display in Report.
		extent.setSystemInfo("Operating System", os);                      
		
		String browser = testContext.getCurrentXmlTest().getParameter("browser"); // This line will fetch the "browser" details from the current testng.xml file we are running. And display in Report.
		extent.setSystemInfo("Browser", browser);
		
		List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups(); // This line will fetch the groups name included in "Included TAG <>" details from the current testng.xml file we are running. And store in the List "includedGroups".
		if(!includedGroups.isEmpty()) {                       // This line will check, If group name is available or not. (If it is not Empty, Then it will move to the next line and display the groups name included in "Included TAG <>") Here we have used not operator "!".
		extent.setSystemInfo("Groups", includedGroups.toString());  // If group name is available, Then it will display in Report. (groups name included in "Included TAG <>")
		}
	}
									// This "result" variable contains all the details about the test Methods. 
	public void onTestSuccess(ITestResult result) {
	
		test = extent.createTest(result.getTestClass().getName());   // This line will Create an entry in the Report and display the class name (Test Case Name) in the Report
		test.assignCategory(result.getMethod().getGroups());         // This line says, Along with the method() name, it will also display groups name(mentioned in this class) in the report
		test.log(Status.PASS,result.getName()+" got successfully executed");	 // This line will update the status as Pass/Fail/Skipped.
		
	}

	public void onTestFailure(ITestResult result) {         // Whenever a Test method is Failed, Then only this onTestFailure method will Trigger.	(Split the below lines to understand)	
		test = extent.createTest(result.getTestClass().getName()); // From result, .getTestClass() is getting the class and from the class .getName() is getting the Name of the Class(TestCase Name).
		test.assignCategory(result.getMethod().getGroups());  // Similarly, From result, .getMethod() is getting the test methods which ever we have executed and from the test methods .getGroups() is getting the group name.
															// And those groups will be attached to the Report as Category wise.
		test.log(Status.FAIL,result.getName()+" got failed");      // Providing the Test Case Failure Information.
		test.log(Status.INFO, result.getThrowable().getMessage());  // Printing the Error Message
		
		try {                                                       // capturescreen() method is present in BaseClass, So we have created object for BaseClass, to call captureScreen().
			String imgPath = new BaseClass().captureScreen(result.getName());  // On the Screen where ever the failure is happen, It will capture the Screenshot of the failure.
			test.addScreenCaptureFromPath(imgPath);                            // And this Statement will Attach the Screenshot to the Report.
												
		} catch (IOException e1) {                           // If the SS is not available, then this it will through Exception.
			e1.printStackTrace();                       // printStackTrace is a predefined method from "e1", It will just display the Exception or Warning Message in Console Window. Thats it. Even if we remove this, No Problem. 
		}                                              // Once we catch the Exception, We need to display the Message.So, printStackTrace() we have used, just to display the Exception Message.
	}

	public void onTestSkipped(ITestResult result) {    // Whenever a Test method is Skipped, Then only this onTestSkipped method will Execute.
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, result.getName()+" got skipped");
		test.log(Status.INFO, result.getThrowable().getMessage());   // It will display the Message, why it got skipped.
	}

	public void onFinish(ITestContext testContext) {
		
		extent.flush();                 // This method will consolidate all the information and Generate the Report.
		                               // Below Statement we are adding additionally to Open the Report Automatically after the Execution 
		String pathOfExtentReport = System.getProperty("user.dir")+"\\reports\\"+repName;    // No Need to Open the Report Manually. 
		File extentReport = new File(pathOfExtentReport);
		
		try {
			Desktop.getDesktop().browse(extentReport.toURI());     // If the extentReport is available it will Open the Report in Browser Automatically.
		} catch (IOException e) {								// If the extentReport is not available it will throw exception.
			e.printStackTrace();
		}

						      // Do Not try Email multiple times or else Gmail account will be Blocked, because we are controlling through Automation. So Gmail Severs will not support this multiple times as this is Production Environment. Try Max 1-2 times. But in the Corporate companies, They have their own servers, So, It will not create any problem.
		/*  try {            // As soon as the Automation Test Execution is completed and Report is generated and Immediately we want to send the Report to the Team automatically. We can use this code to Automatically sent an Email.
		  URL url = new  URL("file:///"+System.getProperty("user.dir")+"\\reports\\"+repName);  // We already have our Reports in Reports Folder in .html Format. That we will open in Browser. So Here We need to Convert the Path into URL Format.
	   
	  // Create the email message 
	  ImageHtmlEmail email = new ImageHtmlEmail();
	  email.setDataSourceResolver(new DataSourceUrlResolver(url));
	  email.setHostName("smtp.googlemail.com"); 		// Here we have to add Company Email. For Example apanda@talentquest.com or smtp.talentquest.com  . (Company's Server)
	  email.setSmtpPort(465);
	  email.setAuthenticator(new DefaultAuthenticator("qatestuser2025@gmail.com","password")); // Need to provide email of Who is sending the Email and Password
	  email.setSSLOnConnect(true);
	  email.setFrom("qatestuser2025@gmail.com");             //Sender
	  email.setSubject("Test Results");
	  email.setMsg("Please find Attached Report....");
	  email.addTo("qatestuser2026@gmail.com");              //Receiver's Email ID. Single or Multiple Email IDs(Distribution List(DL)) Like in Companies we have. 
	  email.attach(url, "extent report", "please check report..."); 
	  email.send();                                         // Will send the email 
	  }
	  catch(Exception e) 
	  { 
		  e.printStackTrace(); 
		  }
	 */ 
		  
		 
	}
	 
			
}