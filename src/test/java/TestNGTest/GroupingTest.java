package TestNGTest;


import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class GroupingTest {

	@Test	(enabled=true, priority=2, groups={"smoke"})
	public void smoke() {
		System.out.println("I am smoke group");
		

	}
	@Test	(enabled=true, priority=0, groups= {"regression"})
	public void regression() {
		System.out.println("I am regression group");
	}
	
	@Test	(enabled=true, priority=1, groups= {"sanity"})
	public void sanity() {
		System.out.println("I am sanity group");
	}
	

}
