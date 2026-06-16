package TestNGTest;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class dependsonmethods {
	@Test	(enabled=false)
	public void login() {
		System.out.println("Successfully logged in");
		
	}
	@Test	(dependsOnMethods="login")
	
	public void dashboard() {
		System.out.println("Execute only if login is passed");
	}

}
