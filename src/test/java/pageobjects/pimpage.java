package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class pimpage extends basepage {
	
	public pimpage(WebDriver driver) {
		
		super(driver);
	}

	@FindBy(xpath="(//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='PIM'])[1]") WebElement btn_pim;
	
	
	@FindBy(xpath="//button[normalize-space()='Add']") WebElement btn_employee;
	
	@FindBy(xpath="//input[@placeholder='First Name']") WebElement text_firstname;
	@FindBy(xpath="//input[@placeholder='Middle Name']") WebElement text_middlename;
	@FindBy(xpath="//input[@placeholder='Last Name']") WebElement text_lastname;
	@FindBy(xpath="//button[@type='submit']") WebElement btn_save;
	
	//Defining action methods
	
	public void buttonpimclk() {
		
		btn_pim.click();
		
	}
	
	public void addemployee() {
		
		btn_employee.click();

	}
	
	public void setfirstname(String firstname){
		text_firstname.sendKeys(firstname);
		
	}
	
	public void setmiddlename(String middlename) {
		text_middlename.sendKeys(middlename);
}
	public void setlastname(String lastname) {
		text_lastname.sendKeys(lastname);
		
	}
	public void clicksave() {
		btn_save.click();
	}
}
