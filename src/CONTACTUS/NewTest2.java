package CONTACTUS;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTest2 {
	WebDriver driver;
	@BeforeTest
	
		public void beforeexecution()
		{
		//set the path to the ChromeDriver executable.

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");


		//create a new instance of the ChromeDriver.

		driver = new ChromeDriver();
		
		   driver.get("https://webdriveruniversity.com/Contact-Us/contactus.html");
		   
    driver.manage().window().maximize(); 
		}
  @Test
  public void Testcase1() 
  {
	  WebElement FirstName = driver.findElement(By.xpath("//*[@id=\"contact_form\"]/input[1]"));
	    FirstName.sendKeys("favas");
	   
  }
  @Test
  public void Testcase2() 
  {
	
	    WebElement Lastname = driver.findElement(By.xpath("//*[@id=\"contact_form\"]/input[2]"));
	    Lastname.sendKeys("ahammad");

  }
  @Test
  public void Testcase3() 
  {
	

	    WebElement Email =driver.findElement(By.xpath("//*[@id=\"contact_form\"]/input[3]"));
	     Email.sendKeys("favasahammad2244@gmail.com");

  }
  @Test
  public void Testcase4() 
  {
	
	     WebElement message =driver.findElement(By.xpath("//*[@id=\"contact_form\"]/textarea"));
	     message.sendKeys("goodluck");
  }
	    @AfterTest 
	    public void  afterececution() 
	    {
          driver.close();
  }
}
