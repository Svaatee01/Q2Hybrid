package uitests;
import org.testng.annotations.Test;

import base.baseTest;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.openqa.selenium.By;
import org.testng.Assert;
import pageobjects.LoginPage;
import jdk.internal.org.jline.utils.Log;
import utilities.ExcelUtils;;

@Listeners(listener.TestListener.class)
public class launchappTest extends baseTest {
	LoginPage page;
	
	@BeforeClass
	public void LoadUrl(){
		
		
		page=new LoginPage(driver);
	}
	
	
	@Test	(priority=0, enabled=true)
	public void LoginandGetTitle() {
		String actualtitle=driver.getTitle();
		String expectedtitle="Swag Labs";
		Assert.assertEquals(actualtitle, expectedtitle);
		Assert.assertTrue(page.isusernamedisplayed());
		Assert.assertTrue(page.ispassworddisplayed());
		Assert.assertTrue(page.islogibtndisplayed());
		log.info("Loggedin successfully");
		}
	
	@Test	(priority=1, enabled=true)
	public void NegativeLogin() {
//		page.loggedin("tryeukfn", "wrongpwd");
//		String error = driver.findElement(By.cssSelector("h3")).getText();
//		Assert.assertTrue(error.contains("Username and password do not match any user in this service"));
//		log.info("Error message is invalid creds is received successfully");
		
		String username =
                ExcelUtils.getTestData("InvalidLogin", "Username");

        String password =
                ExcelUtils.getTestData("InvalidLogin", "Password");

        String expectedError =
                ExcelUtils.getTestData("InvalidLogin", "ExpectedResult");
	}
	
	@Test	(priority=2, enabled=true)
	public void BlankCreds() {
		driver.navigate().refresh();
		driver.findElement(By.id("login-button")).click();
		String error = driver.findElement(By.cssSelector("h3")).getText();
		Assert.assertTrue(error.contains("Username is required"));
		log.info("Error message username is missing is received successfully");
	}
	
	@Test	(priority=3, enabled=true)
	public void LockedUser() {
		page.loggedin("logged_out_user", "secret_sauce");
		String error = driver.findElement(By.cssSelector("h3")).getText();
		Assert.assertTrue(error.contains("Username and password do not match any user in this service"));
		log.info("Error message username and password do not match is received successfully");
	}
	
	@Test	(priority=4, enabled=true)
	public void GetappUrl() {
		driver.navigate().refresh();
		page.loggedin("standard_user", "secret_sauce");
		String expectedurl=driver.getCurrentUrl();
		System.out.println(expectedurl);
		Assert.assertTrue(expectedurl.contains("inventory"));
		log.info("Loggedin url is received successfully");
	}
	
	@Test	(priority=5, enabled=true)
	public void Logout() throws InterruptedException {
		page.logout();
		
	}
}

	
	
	
//	String username =
//            ExcelUtils.getTestData("InvalidLogin", "Username");
//
//    String password =
//            ExcelUtils.getTestData("InvalidLogin", "Password");
//
//    String expectedError =
//            ExcelUtils.getTestData("InvalidLogin", "ExpectedResult");
//	
//		
//
//
//}