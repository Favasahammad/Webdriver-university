package APPEARANDDISAPPEAR;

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

public class NewTestAPPEARANDDISAPPEAR {
WebDriver driver;
@BeforeTest
 public void beforeexcution()
 {
	//set the path to the ChromeDriver executable.
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			//create a new instance of the ChromeDriver.
			 driver = new ChromeDriver();
		    
		    	// Navigate to the web page
		     driver.get("https://webdriveruniversity.com/Accordion/index.html");
		  // Locate the accordion element that triggers expansion/collapse
 }

  @Test
  public void testcase1() { 
	  try {
	    	// Navigate to the web page
	     driver.get("https://webdriveruniversity.com/Accordion/index.html");
	  // Locate the accordion element that triggers expansion/collapse
	     WebElement accordionToggle = driver.findElement(By.xpath("//*[@id=\"manual-testing-accordion\"]"));
	  // Click to expand the accordion section
	     accordionToggle.click();
	  // Set up an explicit wait for the text to appear
	     WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	       WebElement textElement =wait.until( ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"manual-testing-description\"]/p")));
	  
	    // Verify the text appeared
	       if(textElement.isDisplayed())
	  
	     {
	    	 System.out.println("textappearedintheaccordionsection");
	     }
	     else
	     {
	    	 System.out.println("textdidnotappeareasexpected");
	     }
	   //Close the accordion by clicking the toggle again
	     //accordionToggle.click();
	     //wait for the text to disappear
	    //wait.until(ExpectedConditions.invisibilityOf(textElement));
	     }
	        finally {
	     //close the driver 
	     //driver.quit();
	}
  }
 
	        
@AfterTest
 public void afterexecution()
	        
	        {

	       // driver.close();
     }
     }
    

