package pageobjects;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginPage {
	
	WebDriver driver;
	
	By username=By.id("user-name");
	By password=By.id("password");
	By loginbutton=By.id("login-button");
	By errormsg=By.cssSelector("h3");
	By menubutton=By.id("react-burger-menu-btn");
	By logoutbutton=By.id("logout_sidebar_link");
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	
	public void enterusername(String user) {
		driver.findElement(username).sendKeys(user);
		
	}
	public void enterpassword(String pwd) {
		driver.findElement(password).sendKeys(pwd);
	}
	
	
	
	public void loggedin(String username, String password) {
		enterusername(username);
		enterpassword(password);
		clicklogin();
	}
	
	public void clicklogin() {
		driver.findElement(loginbutton).click();
		
	}

	public String errormessage(String errormsg) {
		return errormsg;	
	}
	
	
	public void logout() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.findElement(menubutton).click();
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inventory_sidebar_link")));
		Thread.sleep(3000);
		driver.findElement(logoutbutton).click();
		Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo"));
	}
	
	public String NegativeLogin(String errormsg) {
		return errormsg;
	}
	
	public boolean isusernamedisplayed() {
		return driver.findElement(username).isDisplayed();
	}
	public boolean ispassworddisplayed() {
		return driver.findElement(password).isDisplayed();
	}
	public boolean islogibtndisplayed() {
		return driver.findElement(loginbutton).isDisplayed();
	}
}
