package DATAPICKER;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class datapicker {
	WebDriver driver;
	@BeforeTest
	 public void beforeexcution()
	 { 
		//set the path to the ChromeDriver executable.
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
				//create a new instance of the ChromeDriver.
				WebDriver driver = new ChromeDriver();
				//navigate to the automation demo site page using GET method.
				driver.get("https://webdriveruniversity.com/Datepicker/index.html");
				
				driver.manage().window().maximize();
		
	 }
  @Test
  public void testcase1() throws InterruptedException {
	  String Month = "April 2002";
		
	  //xpath of datepicker element 
	WebElement datepickerinput  = driver.findElement(By.xpath("//*[@id=\"datepicker\"]/input"));
	datepickerinput.click();
		
	Thread.sleep(2000);
		while(true)
		{

		 String monthyeartext = driver.findElement(By.xpath("/html/body/div[2]/div[1]/table/thead/tr[1]/th[2]")).getText();
		 	 
		 if (monthyeartext.equals(Month))
		 { 
			 
		 break;
		 
              }
		 else 
		    {
		 WebElement leftarrow = driver.findElement(By.xpath("/html/body/div[2]/div[1]/table/thead/tr[1]/th[1]"));
		  leftarrow.click();

		 }

		 }
	
		WebElement Day = driver.findElement(By.xpath("/html/body/div[2]/div[1]/table/tbody/tr[2]/td[5]"));

		Day.click();

  }
  @AfterTest
  public void afterexecution()
   
     {

    // driver.close();
  }
}
