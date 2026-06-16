package UIAutomationTechniques;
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
import java.util.List;
import java.util.Map;

public class FindWebElements {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("http://www.ajayautomates.com/");
		List<WebElement> links = driver.findElements(By.tagName("a")); //13
		
		System.out.println("Total links count is" +links.size());
		
		for(int i=0;i<links.size();i++)
		{
			String linktext=links.get(i).getText();
			System.out.println(linktext);
		}
		driver.quit();
		
	}
}