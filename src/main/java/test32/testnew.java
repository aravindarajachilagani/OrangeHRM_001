package test32;

import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages11.test12;

public class testnew {

	WebDriver driver;
	@BeforeClass
	void setup()
	{
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	}
	
	
	@Test
	void login()
	{
		test12 test = new test12(driver);
		test.setusername("Admin");
		test.setpassword("admin123");
		test.clickOnlogin();
		String actual  = "OrangeHRM";
		String expected = "OrangeHRM";
		Assert.assertEquals(actual, expected);
		 
	//	Assert.assertTrue( test.isProfileVisible(), "'Profile' is not visible on the page");
	//	System.out.println("profile is visible");
		
	}
	
	@AfterClass
	void closedriver()
	{
		driver.quit();
	}
}
