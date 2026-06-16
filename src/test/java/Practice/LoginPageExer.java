package Practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPageExer {
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://rahulshettyacademy.com/loginpagePractise/");
	WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(10));
	driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
	driver.findElement(By.id("password")).sendKeys("Learning@830$3mK2");
	driver.findElement(By.xpath("//input[@value='user']")).click();
//	Thread.sleep(5000);
//	driver.switchTo().alert();
	driver.findElement(By.xpath("//button[@id='okayBtn']")).click();	
	driver.findElement(By.xpath("//select[@class='form-control']")).click();
	driver.findElement(By.xpath("//option[@value='consult']")).click();
	driver.findElement(By.id("terms")).click();
	driver.findElement(By.id("signInBtn")).click();
//	Thread.sleep(10000);
//	driver.findElement(By.xpath("//button[@aria-label='Close']")).click();
	driver.quit();
	
	}
		

}
