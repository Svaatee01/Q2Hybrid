package TestNGTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class Checkboxes {
	WebDriver driver;
	
	@Test(enabled=true)
	
	public void checkbox() {
		driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/checkboxes");	
	WebElement chbox = driver.findElement(By.xpath("(//input[@type='checkbox'])[1]"));
	WebElement chbox2 = driver.findElement(By.xpath("(//input[@type='checkbox'])[2]"));
	chbox.click();	
	chbox2.click();

		
	}

}
