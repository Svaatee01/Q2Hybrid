package TestNGTest;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameters;

import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Mousehovertest {
	WebDriver driver;
	
	public void Mousehover() throws InterruptedException {
		
	driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/hovers");
	WebElement imageelement = driver.findElement(By.xpath("(//div[@class='figure'])[1]"));
	WebElement profilelink = driver.findElement(By.xpath("(//a[contains(text(),'View profile')])[1]"));		
	Actions actions = new Actions(driver);
	actions.moveToElement(imageelement).perform();
	Thread.sleep(5000);
	profilelink.click();
	Thread.sleep(5000);
	driver.quit();
	}
}