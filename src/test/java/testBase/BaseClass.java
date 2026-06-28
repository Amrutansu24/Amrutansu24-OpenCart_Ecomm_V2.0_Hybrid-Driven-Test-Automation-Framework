package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
							// Here We have achieved Re-Usability. This Base Class methods we are going to reuse in multiple test classes(Test Cases).
public static WebDriver driver;
public Logger logger; 		// This will be import from org.apache.logging.log4j.Logger;
public Properties prop; 
	
	@BeforeClass (groups = {"Sanity", "Regression", "Master"})
	@Parameters({"os","browser"})
	public void setUp(String os, String br) throws IOException
	{
		// Loading config.properties file. Here, we are using FileReader Class, We can also use FileInputStream Class.
		FileReader file = new FileReader("./src//test//resources//config.properties");
		prop = new Properties();
		prop.load(file);
								// We need to do configuration of log4j in this BaseClass. 
		logger = LogManager.getLogger(this.getClass());		// Their is a predefined class LogManager and .getLogger is a method in LogManager class. 
				// this.getClass() will get the class name dynamically at runtime and for that particular class. And LogManager.getLogger will get the logger  
					// and that we need to store into a variable. This variable we will use to generate the logs for every test case.
		if(prop.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			DesiredCapabilities capabilities=new DesiredCapabilities();		// DesiredCapabilities is a Class used to specify the OS and Browser name,etc	 
			
			//os
			if(os.equalsIgnoreCase("windows"))
			{
				capabilities.setPlatform(Platform.WIN10);
			}
			else if(os.equalsIgnoreCase("linux"))
			{
				capabilities.setPlatform(Platform.LINUX);
				
			}
			else if (os.equalsIgnoreCase("mac"))
			{
				capabilities.setPlatform(Platform.MAC);
			}
			else
			{
				System.out.println("No matching os");
				return;
			}
			
			//browser
			switch(br.toLowerCase())
			{
			case "chrome": capabilities.setBrowserName("chrome"); break;
			case "edge": capabilities.setBrowserName("MicrosoftEdge"); break;
			case "firefox": capabilities.setBrowserName("firefox"); break;
			default: System.out.println("No matching browser"); return;
			}
			
			driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),capabilities);
		}
		
				
		if(prop.getProperty("execution_env").equalsIgnoreCase("local"))
		{

			switch(br.toLowerCase())
			{
			case "chrome" : driver=new ChromeDriver(); break;
			case "edge" : driver=new EdgeDriver(); break;
			case "firefox": driver=new FirefoxDriver(); break;
			default : System.out.println("Invalid browser name.."); return;
			}
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(prop.getProperty("openCartURL")); // reading url from properties file.
		driver.manage().window().maximize();
	}
	
	@AfterClass (groups = {"Sanity", "Regression", "Master"})
	public void tearDown()
	{
		driver.quit();
	}
	
	public String randomString()
	{
		String generatedString = RandomStringUtils.randomAlphabetic(5);
		return generatedString;	
	}
	
	public String randomNumber()
	{
		String generatedNumber = RandomStringUtils.randomNumeric(10);
		return generatedNumber;
	}
	
	public String randomAlphaNumeric()
	{
		String generatedString = RandomStringUtils.randomAlphabetic(3);
		String generatedNumber = RandomStringUtils.randomNumeric(3);
		return (generatedString + "@" + generatedNumber);	
	}
	
	public String captureScreen(String tname) throws IOException {       // Whenever a Test method is Failed, Then only onTestFailure method will Trigger and will call this "captureScreen" method to take the Screenshot.
                                                                       // Here "tname" refers to the Test Name
		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());  // we will save with the Screenshot along with TimeStamp.      
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;       // "TakeScreenshot"  is a Interface which takes the Screenshot.
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;                   // This line will attach the Screenshot to the Report from "screenshots" Folder.

	}

}
