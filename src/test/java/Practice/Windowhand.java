package Practice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Windowhand {
	@Test(enabled=true)

	public void winhand() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
		driver.findElement(By.xpath("(//a[@class=\"blinkingText\"])[1]")).click();
		Thread.sleep(5000);
		Set<String> windows=driver.getWindowHandles();
		Iterator<String> it=windows.iterator();
		String ParentId=it.next();
		String ChildId=it.next();
		driver.switchTo().window(ChildId);
		
		Thread.sleep(5000);
		String uname=driver.findElement(By.xpath("//p[@class='im-para red']")).getText().split("at")[1].trim().split(" ")[0];
		System.out.println(uname);
		driver.switchTo().window(ParentId);
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys(uname);
		
		
		
		
//		Set<String>Windows=driver.getWindowHandles();
//		Iterator<String> It=Windows.iterator();
//		String ParentId=It.next();
//		String ChildId=It.next();
//		driver.switchTo().window(ChildId);
//		

	}

}
