package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

//This class is designed to be extended by other specific page classes (e.g., LoginPage, HomePage)(Re-Usability). It centralizes common properties and behaviors, reducing code duplication.
public class BasePage {
	
	WebDriver driver; // Declares a WebDriver instance that will be used to interact with web elements on the page.
	// Constructor
	public BasePage(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver,this); //Initializes all the WebElements in the class annotated with @FindBy using the provided WebDriver instance.Binds the driver and the current page class to enable efficient interaction with web elements.
	}

}
