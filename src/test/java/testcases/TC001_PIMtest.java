package testcases;

import org.testng.annotations.Test;

import pageobjects.loginpage;
import pageobjects.pimpage;

public class TC001_PIMtest extends BaseClass {
	
		@Test
	public void clickpim() {
			
		logger.info("logger msg started");
		
		loginpage lp=new loginpage(driver);
		lp.setusername("Admin");
		lp.setpassword("admin123");
		lp.clicklogin();
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		pimpage pm=new pimpage(driver);
		pm.buttonpimclk();
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	pm.addemployee();
	pm.setfirstname(randomstring().toUpperCase());	
	pm.setmiddlename(randomstring().toUpperCase());
	pm.setlastname(randomstring().toUpperCase());
	pm.clicksave();
	}
	
	}
