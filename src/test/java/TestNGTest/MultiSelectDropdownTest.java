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

public class MultiSelectDropdownTest {
	
		WebDriver driver;
		@Test
			public void dropdownvalidation() throws InterruptedException {
				driver=new ChromeDriver();
				driver.get("https://syntaxprojects.com/basic-select-dropdown-demo.php");
				WebElement dropdownselect = driver.findElement(By.xpath("//select[@id='multi-select']"));
				Select dropdown= new Select(dropdownselect);
				if(dropdown.isMultiple()) {
					dropdown.selectByVisibleText("California");
					dropdown.selectByVisibleText("New Jersey");
					List<WebElement> selectedoptions = dropdown.getAllSelectedOptions();
					System.out.println("Selected values are:");	
					for(int i =0;i<selectedoptions.size();i++) {
						WebElement option = selectedoptions.get(i);
						System.out.println(option.getText());
					} 
					}	
				else  {
					System.out.println("This is Not a multi select dropdown");
					}
					
					driver.quit();
					
			}

			
				}

