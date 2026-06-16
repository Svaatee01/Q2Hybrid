package uitests;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import base.baseTest;

import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class logintest{

	WebDriver driver;
	@BeforeClass
	public void browsersetup()
	{
		 ChromeOptions options = new ChromeOptions();
		    // Disable password manager completely
		    Map<String, Object> prefs = new HashMap<>();
		    prefs.put("credentials_enable_service", false);
		    prefs.put("profile.password_manager_enabled", false);
		    prefs.put("profile.password_manager_leak_detection", false);

		    options.setExperimentalOption("prefs", prefs);

		    //Extra arguments (important)
		    options.addArguments("--disable-notifications");
		    options.addArguments("--disable-save-password-bubble");
		    options.addArguments("--disable-infobars");

		    driver = new ChromeDriver(options);
		    driver.manage().window().maximize();
		    driver.get("https://www.saucedemo.com/");
	}
	
	@Test (priority=0,enabled=true)
	public void launchappandvalidatetitle() {
		
		String actualpagetitle =driver.getTitle(); // return swag labs
		String expectedpagetitle= "Swag Labs";
		AssertJUnit.assertEquals(actualpagetitle, expectedpagetitle);
		AssertJUnit.assertTrue(driver.findElement(By.id("user-name")).isDisplayed());
		AssertJUnit.assertTrue(driver.findElement(By.id("password")).isDisplayed());
		AssertJUnit.assertTrue(driver.findElement(By.id("login-button")).isEnabled());
	}
	
	@Test(priority=1,enabled=true)
	public void invalidLoginTest() {
	driver.findElement(By.id("user-name")).sendKeys("wrong_user");
	driver.findElement(By.id("password")).sendKeys("wrong_pass");
	driver.findElement(By.id("login-button")).click();

	String error = driver.findElement(By.cssSelector("h3")).getText();
	AssertJUnit.assertTrue(error.contains("Username and password do not match"));
	}
	
	@Test(priority=2,enabled=true)
	public void emptyCredentialsTest() {
		driver.navigate().refresh();
	    driver.findElement(By.id("login-button")).click();
	    String error = driver.findElement(By.cssSelector("h3")).getText();
	    AssertJUnit.assertTrue(error.contains("Username is required"));
	}
	
	@Test(priority=3,enabled=true)
	public void lockedUserTest() {
	driver.navigate().refresh();	
	driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
	driver.findElement(By.id("password")).sendKeys("secret_sauce");
	driver.findElement(By.id("login-button")).click();
	String error = driver.findElement(By.cssSelector("h3")).getText();
	Assert.assertTrue(error.contains("locked out"));
	}
	
	@Test (priority=4,enabled=true)
	public void logintoapp() {
		driver.navigate().refresh();
		WebElement username = driver.findElement(By.id("user-name"));
		username.sendKeys("standard_user");
		
		WebElement password =driver.findElement(By.id("password"));
		password.sendKeys("secret_sauce");
		
		WebElement loginbtn =driver.findElement(By.name("login-button"));
		loginbtn.click();
		// after login
		String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("inventory"));
	}
	
	@Test(priority=5 ,enabled=true)
	public void logoutTest() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Step 1: Click menu button
	    driver.findElement(By.id("react-burger-menu-btn")).click();

	    // Step 2: Wait until logout is visible
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logout_sidebar_link")));

	    // Step 3: Click logout
	    driver.findElement(By.id("logout_sidebar_link")).click();

	    // Step 4: Validate
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button")));
	    Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo"));
	}
	
	@AfterClass
	public void teardown()
	{
		driver.quit();
	}
}