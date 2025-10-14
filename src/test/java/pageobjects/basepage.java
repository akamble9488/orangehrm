package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class basepage {
	
	//Constructor required for all pages so we define it in base page so all pages can call &use it.
	//Reusability is more and not required to define on every page
	
WebDriver driver;
	
	//Defining constructor
	
	basepage(WebDriver driver){
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}

}
