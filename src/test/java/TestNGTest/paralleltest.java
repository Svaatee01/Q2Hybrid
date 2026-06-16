package TestNGTest;


import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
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

public class paralleltest{
	WebDriver driver;

@BeforeClass
public void LoadUrl(){
	
	driver= new ChromeDriver();
	driver.get("https://www.saucedemo.com");
//	driver.quit();
	
}


@Test	(priority=0, enabled=true)
public void LoginandGetTitle() {
	String actualtitle=driver.getTitle();
	String expectedtitle="Swag Labs";
	Assert.assertEquals(actualtitle, expectedtitle);
	Assert.assertTrue(driver.findElement(By.id("user-name")).isDisplayed());
	Assert.assertTrue(driver.findElement(By.id("password")).isDisplayed());
	Assert.assertTrue(driver.findElement(By.id("login-button")).isDisplayed());
	}

@Test	(priority=1, enabled=true)
public void NegativeLogin() {
	driver.findElement(By.id("user-name")).sendKeys("abctyhgt");
	driver.findElement(By.id("password")).sendKeys("wrongpwd");
	driver.findElement(By.id("login-button")).click();
	String errormessage = driver.findElement(By.cssSelector("h3")).getText();
	Assert.assertTrue(errormessage.contains("Username and password do not match any user in this service"));
}
}