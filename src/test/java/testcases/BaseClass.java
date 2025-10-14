package testcases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	WebDriver driver;
	public Logger logger;

	@BeforeClass
	@Parameters({"browser","url"})
	public void setup(String browser,String url) {
		
		logger=LogManager.getLogger(this.getClass()); //log4j
		
		switch(browser) {
		
		case "chrome" : driver=new ChromeDriver();break;
		case "edge" : driver=new EdgeDriver();break;
		default : System.out.println("Invalid browser");return;
		
		}
		
		
		driver.get(url);
		driver.manage().window().maximize();
	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		
	}
	
	@AfterClass
	public void teardown() {
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.close();
	}
	
	public String randomstring() {
		String alphabet=RandomStringUtils.randomAlphabetic(7);
		
		return alphabet;
		
	}
	
	public String randomnumber() {
		String number=RandomStringUtils.randomNumeric(10);
		return number;
	}


}
