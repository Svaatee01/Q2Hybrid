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

public class fileupload {

WebDriver driver;
	
	@Test
	public void upload() throws InterruptedException {
		
		driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/upload");	
		WebElement choose=driver.findElement(By.id("file-upload"));
		choose.sendKeys("C://Users//Swati//Downloads//6921554.jpg");
		WebElement upload=driver.findElement(By.id("file-submit"));
		upload.click();
		WebElement successmsg= driver.findElement(By.tagName("h3"));
		Assert.assertEquals(successmsg.getText(), "File Uploaded!");
		
	    driver.quit();
	}
	    
	   
}

