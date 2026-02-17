package AJAX;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AJAXLOADER {
	WebDriver driver;
	@BeforeTest
	  public void  beforeexecution() {
	//set the path to the ChromeDriver executable.
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			//create a new instance of the ChromeDriver. 
			 driver = new ChromeDriver();
			//navigate to the automation demo site page using GET method.
		     driver.get("https://webdriveruniversity.com/Ajax-Loader/index.html");
		  // Define the AJAX loader element
	}
  @Test
  public void testcase1() {
	  // Define the AJAX loader element
      By ajaxloader =By.id("loader");
   // Wait for the AJAX loader to disappear
      WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

	  wait.until(ExpectedConditions.invisibilityOfElementLocated(ajaxloader));
	    // Now the "Click Me!" button should be clickAble, so locate and click it
	       WebElement clickMeButton = driver.findElement(By.xpath("//*[@id=\"button1\"]"));
	       clickMeButton.click();
	    // After clicking, wait for the button to appear

	         WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"button1\"]/p")));
	      // Verify that the button content is displayed
	         System.out.println("modal text:"+modal.getText());
		}
  @AfterTest
  public void afterexecution()
 	        
 	        {

 	       // driver.close();
 }
  }

