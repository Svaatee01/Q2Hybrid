package General;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class commoncode {
	WebDriver driver;
	
	public void browser() {
		driver=new ChromeDriver();
		driver.get("www.google.com");
	}
	

	@Test (priority=0,enabled=true)
	public void verifybrokenlinks() {	
		
	    
	}
	@AfterClass
	public void teardown()
	{
		driver.quit();
	}	
}
	