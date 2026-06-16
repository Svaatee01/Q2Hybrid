package Practice;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class AcceptInsCert {
	@Test(enabled=true)
public void InsCrt() throws IOException {
		
		ChromeOptions options= new ChromeOptions();
		options.setAcceptInsecureCerts(true);
	
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://expired.badssl.com/");
		File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("C:\\Users\\Swati\\Screenshot.png"));
	}
}