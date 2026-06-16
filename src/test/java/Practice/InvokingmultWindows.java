package Practice;

import java.util.Iterator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class InvokingmultWindows {

	public static void main(String[] args) {

			WebDriver driver= new ChromeDriver();
			driver.get("https://rahulshettyacademy.com/angularpractice/");
			driver.switchTo().newWindow(WindowType.TAB);
			Set<String> handles=driver.getWindowHandles();
			Iterator<String> it=handles.iterator();
			String parentwindow=it.next();
			String Childwindow=it.next();
			driver.switchTo().window(Childwindow);
			driver.get("https://rahulshettyacademy.com/");
			String coursename=driver.findElements(By.cssSelector("a[href*="https://courses.rahulshettyacademy")));
	}

}
