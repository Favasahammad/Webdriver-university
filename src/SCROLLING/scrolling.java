package SCROLLING;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class scrolling {
WebDriver driver;
@BeforeTest
public void beforeexcution()
{ 
	//set the path to the ChromeDriver executable.
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			//create a new instance of the ChromeDriver.
        driver = new ChromeDriver();
			//navigate to the automation demo site page using GET method.
			driver.get("https://webdriveruniversity.com/Scrolling/index.html");
		
			driver.manage().window().maximize();
}
  @Test
  public void  Testcase1() {
	// Create an instance of JavascriptExecutor
			JavascriptExecutor js = (JavascriptExecutor) driver;
			// Find the specific element to scroll to
			WebElement Element = driver.findElement(By.xpath("//*[@id=\"zone1\"]"));
			// Scroll the page until the element is in view
			js.executeScript("arguments[0].scrollIntoView(true)", Element);
  }
  @AfterTest
  public void afterexecution()
   
     {

    // driver.close();
}
}