package PAGEOBJECTMODEL;

import javax.lang.model.element.Element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTest  {
	WebDriver driver;
	@BeforeTest
	public void beforeexecution(){
		       //set the path to the ChromeDriver executable.
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\favas\\OneDrive\\Desktop\\AUTOMATION\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
				//create a new instance of the ChromeDriver.
			     driver = new ChromeDriver();
				//navigate to the automation demo site page using GET method.
				driver.get("https://webdriveruniversity.com/Page-Object-Model/index.html");
				
				driver.manage().window().maximize();
	}
  @Test
  public void Testcase1() {
	//locate the element you want to click
			WebElement Element = driver.findElement(By.xpath("//*[@id=\"carousel-example-generic\"]/a[2]/span"));
			Element.click();
  } 
  @AfterTest

  public void afterexecution()
  
  {

  //driver.close();

  }

  }

