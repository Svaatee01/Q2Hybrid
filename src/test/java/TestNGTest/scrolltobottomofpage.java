package TestNGTest;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class scrolltobottomofpage {
	
	
	WebDriver driver;
	@Test (enabled=true)
	public void scrollbottom() throws InterruptedException {
		driver=new ChromeDriver();
		driver.get("https://www.selenium.dev/documentation/webdriver/");	
		WebElement linkname= driver.findElement(By.xpath("//a[text()='Browser interactions']"));
		JavascriptExecutor jse= (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView(true);",linkname);
		Thread.sleep(5000);
		linkname.click();
		Thread.sleep(5000);
		driver.quit();
}
}

