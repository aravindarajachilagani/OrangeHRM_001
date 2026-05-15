package test32;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages11.aravind;

public class raja {

	WebDriver driver;
	@BeforeClass
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		
		
	}
	
	
	@Test
	public void login() throws InterruptedException
	{
		aravind ara = new aravind(driver);
		ara.setUsername("Admin");
		ara.setpassword("admin123");
		ara.clickonlogin();
		Thread.sleep(2);
		Assert.assertTrue(ara.isprofilevisible(), "my profile");
	}
	
	
	@AfterClass
	void closedriver()
	{
		driver.quit();
	}

}
