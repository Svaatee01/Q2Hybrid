package PracticeAuto;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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

public class FindElement {
	WebDriver driver;
	@BeforeClass(enabled=true)
	
	public void url() {
		driver= new ChromeDriver();
		driver.get("http://www.ajayautomates.com/");
	}
	@Test(enabled=true, priority=0)
	public void find() {
	
	WebElement username= driver.findElement(By.xpath("(//input[@class='form-control form-line'])[1]"));	
	username.sendKeys("Swati Awasthi");	
	WebElement email =driver.findElement(By.xpath("(//input[@class='form-control form-line'])[2]"));
	email.sendKeys("shuklaswati37@gmail.com");
	}
	
	@Test(enabled=true, priority=1)
	public void button() {
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("document.body.style.zoom = '40%'");
	WebElement btn=driver.findElement(By.xpath("//button[@type='submit']"));
	btn.click();
	String title= "Home - Ajay Automates";
	String actualtitle=driver.getTitle();
	Assert.assertEquals(actualtitle, title);
	System.out.println(actualtitle);

	List<WebElement> links= driver.findElements(By.tagName("a"));
	for (int i=0;i<links.size();i++) {
		String s=links.get(i).getText();
		System.out.println(s);
	}
	}

}
