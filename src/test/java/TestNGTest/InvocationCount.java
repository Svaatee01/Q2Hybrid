package TestNGTest;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class InvocationCount {
	@Test(invocationCount=10)
	public void Invo1() {
		System.out.println("I will be executed 10 times");
		
	}
	@Test
	
	public void Invo2() {
		System.out.println("regression");
	}

}
