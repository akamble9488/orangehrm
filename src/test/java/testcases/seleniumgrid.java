package testcases;

import java.io.IOException;
import java.net.URL;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class seleniumgrid {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver;
		String baseurl,nodeurl;
		baseurl="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		nodeurl=" http://192.168.1.4:4444/wd/hub";
		DesiredCapabilities capability=new DesiredCapabilities();
		capability.setBrowserName("chrome");
		capability.setPlatform(Platform.WIN11);
		
		driver=new RemoteWebDriver(new URL(nodeurl),capability);
	
		driver.get(baseurl);
		driver.close();
	}
	           

}

