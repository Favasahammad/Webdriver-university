package login;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTestlogin {
	WebDriver driver;

	@BeforeTest

	public void beforeexecution()

	{

	//set the path to the ChromeDriver executable.

	System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");


	//create a new instance of the ChromeDriver.

	driver = new ChromeDriver();


	driver.get("https://webdriveruniversity.com/Login-Portal/index.html");


	//maximize the window

	driver.manage().window().maximize();



	}
  @Test
  public void Testcase1()

  {

  String actualTitle = driver.getTitle();

  System.out.println(actualTitle);

  }
  @Test
  public void Testcase2()
  {
  WebElement Uname = driver.findElement(By.xpath("//*[@id=\"text\"]"));
  Uname.sendKeys("Favas Ahammad");
 WebElement pwd = driver.findElement(By.xpath("//*[@id=\"password\"]"));
  pwd.sendKeys("jannath@2025");
  	
  WebElement submit = driver.findElement(By.xpath("//*[@id=\"login-button\"]"));
  submit.click();
  }
  @Test
  public void Testcase3() throws InterruptedException
  {
	  WebElement Login = driver.findElement(By.xpath("//*[@id=\"login-button\"]"));

	  Login.click();

	  Alert alert1=driver.switchTo().alert();


	  String alertmsg=driver.switchTo().alert().getText();


	  System.out.println(alertmsg);

	  Thread.sleep(5000);

	  alert1.accept();

	  }
  @AfterTest
  public void afterexecution()
  {
	  driver.close();
  }
}
