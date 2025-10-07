package SearchTrain;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SearchTarinTestcase
{
	WebDriver driver;
  @BeforeTest
  public void LaunchB() 
  {
	  WebDriverManager.chromiumdriver().setup();
	  ChromeOptions co=new ChromeOptions();
	  co.addArguments("--disable-notifications");
      co.addArguments("--disable-infobars");
      co.addArguments("--disable-popup-blocking");
	   driver=new ChromeDriver(co);
	  driver.manage().window().maximize();
  }
  @Test
  public void SearchTrain() throws InterruptedException
  {
	  driver.get("https://www.yatra.com/trains");
	  Thread.sleep(2000);
	  try {
		    WebElement closeBtn = driver.findElement(By.xpath("//img[contains(@alt, 'cross')][1]"));
		    closeBtn.click();
		    System.out.println("Login popup closed.");
		} catch (Exception e) {
		    System.out.println("No login popup displayed.");
		}
	  Thread.sleep(2000);
	 WebElement start= driver.findElement(By.id("input-with-icon-adornment"));
	 WebElement text= driver.findElement(By.xpath("//p[@class='MuiTypography-root MuiTypography-body1  css-vvz22w'][1]"));
	  WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	  wait.until(ExpectedConditions.elementToBeClickable(text)).click();
	  Thread.sleep(2000);
	  
	  
	  driver.findElement(By.id("input-with-icon-dropded")).sendKeys("Delhi");
	  driver.findElement(By.id("journeyDateInput")).click();
	  // select tomorrow's date (pseudo)
	  driver.findElement(By.xpath("//td[@class='next-day']")).click();
	  driver.findElement(By.id("searchBtn")).click();
	  boolean results = driver.findElements(By.cssSelector(".train-list")).size() > 0;
	  System.out.println(results ? "Train results displayed" : "No results found");
	  driver.quit();
	  
	  
	  
  }
}
