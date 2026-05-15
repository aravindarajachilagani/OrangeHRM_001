package TestCases;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import PageObject.EmployyePage;
import PageObject.LoginPage;
import TestBase.baseclass;

public class AddEmployee extends baseclass {
	
	@BeforeClass
	public void verify_login() throws InterruptedException {
		LoginPage LP = new LoginPage(driver);
		LP.setUsername("Admin");
		LP.setpassword("admin123");
		LP.clicklogin();
		
	}
		@Test
		public void employee() throws InterruptedException {
		EmployyePage EP= new EmployyePage(driver);
		EP.clickPIM();
		Thread.sleep(3000);	
		EP.ClickAddEmployee();
		Thread.sleep(3000);
		EP.setFirstname("Ser Duncan");
		EP.setLastname("The Tall");
		EP.clickOnsave();
		String empID = EP.captureEmployeeID();
	    System.out.println("Generated Employee ID is: " + empID);
	    EP.clickOnsave();
		
		
				
	}

	
}
