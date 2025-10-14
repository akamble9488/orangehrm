package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class loginpage extends basepage {
	
	//Calling constructor from basepage class
	
	public loginpage(WebDriver driver){
	
	super(driver);
	
	}
	
	// Defining Locators 
	@FindBy(xpath="//input[@placeholder='Username']") WebElement text_username;
	@FindBy(xpath="//input[@placeholder='Password']") WebElement text_password;
	@FindBy(xpath="//button[@type='submit']") WebElement btn_login;
	


	//Defining action methods
	
	public void setusername(String username){
		
		text_username.sendKeys(username);
		
		
	}
	
	public void setpassword(String password) {
		
		text_password.sendKeys(password);
		
	}
	
	public void clicklogin() {
		btn_login.click();
	}
}


