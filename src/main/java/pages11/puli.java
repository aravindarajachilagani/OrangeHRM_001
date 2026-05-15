package pages11;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class puli {

	public static void main(String[] args) throws InterruptedException {
	
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.amazon.in/");
	driver.manage().window().maximize();
	
	
	driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("realme8");
//	List<WebElement>search=driver.findElements(By.xpath("//input[@id='twotabsearchtextbox']"));
   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
   wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='left-pane-results-container']")));
   driver.findElement(By.xpath("//div[@id='sac-suggestion-row-5']")).click();
	
//	driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).sendKeys(Keys.ENTER);
	
	
	}
}
