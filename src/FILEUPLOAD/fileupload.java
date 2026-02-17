package FILEUPLOAD;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class fileupload {
	WebDriver driver;
	@BeforeTest
	 public void beforeexcution()
	 { 
	//set the path to the ChromeDriver executable.
			System.setProperty("webdriver.chrome.driver","C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\\\chromedriver.exe");
			//create a new instance of the ChromeDriver.
		 driver = new ChromeDriver();
			//navigate to the automation demo site page using GET method.
			driver.get("https://webdriveruniversity.com/File-Upload/index.html?filename=download.jpg");
			// maximize the window
			driver.manage().window().maximize();
	 }
  @Test
  public void testcase1() {
	  WebElement choosefile = driver.findElement(By.xpath("//*[@id=\"myFile\"]"));
		//upload file  path
		choosefile.sendKeys("C:\\Users\\favas\\OneDrive\\Pictures\\Screenshots");
		try

		{

		Thread.sleep(5000);

		}

		catch(InterruptedException e)

		{

		e.printStackTrace();

		}
		WebElement submit =driver .findElement(By.xpath("//*[@id=\"submit-button\"]"));
		submit.click();
	}
  
@AfterTest
public void afterexecution()
 
   {

   //driver.close();
}
}
