package mavendemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Mvntest 
{
	WebDriver driver;
	
	@BeforeTest
	public void url()
	{
		driver = new ChromeDriver();
		driver.get("https://proleed.academy/exercises/selenium/automation-practice-form-with-radio-button-check-boxes-and-drop-down.php");
		driver.manage().window().maximize();
	}
	
	@Test(priority=1)
	public void logo() throws InterruptedException
	{
		driver.findElement(By.xpath("(//img[@class='img-fluid'])[1]")).isDisplayed();
		String exp = "https://proleed.academy/exercises/selenium/automation-practice-form-with-radio-button-check-boxes-and-drop-down.php" ;
		String act = driver.getCurrentUrl();
		Assert.assertEquals(act, exp);
		Thread.sleep(2000);
	}
	
	@Test(priority =2)
	public void form() 
	{
		
		WebElement w1 = driver.findElement(By.id("prefix"));
		Select s1 = new Select(w1);
		s1.selectByValue("ms.");
		
		driver.findElement(By.id("firstname")).sendKeys("Pavya");
		driver.findElement(By.id("lastname")).sendKeys("M");
		
		WebElement w2 = driver.findElement(By.id("current"));
		w2.click();
		
		driver.findElement(By.name("fathername")).sendKeys("Mani");
		driver.findElement(By.name("mothername")).sendKeys("SelviMani");
		
		WebElement w3 = driver.findElement(By.xpath("//input[@id='drivinglicense']"));
		w3.click();
		
		driver.findElement(By.id("identity_number")).sendKeys("15");
		driver.findElement(By.id("female")).click();
		
		WebElement month = driver.findElement(By.xpath("//select[@id='dob_month']"));
		Select s2 = new Select(month);
		s2.selectByVisibleText("October");
		
		WebElement date = driver.findElement(By.xpath("//select[@id='dob_date']"));
		Select s3 = new Select(date);
		s3.selectByVisibleText("15");
		
		WebElement year = driver.findElement(By.xpath("//select[@id='dob_year']"));
		Select s4 = new Select(year);
		s4.selectByVisibleText("1981");
		
		driver.findElement(By.id("single")).click();
		
		WebElement code = driver.findElement(By.xpath("//select[@id='country_code']"));
		Select s5 = new Select(code);
		s5.selectByValue("54");
		
		driver.findElement(By.xpath("//input[@id='mobile']")).sendKeys("5676876787");
		
		WebElement nationality = driver.findElement(By.xpath("//select[@id='nationality']"));
		Select s6 = new Select(nationality);
		s6.selectByValue("argentinean");
		
		driver.findElement(By.name("address")).sendKeys("33,Ganesh garden");
		driver.findElement(By.id("state")).sendKeys("TN");
		
		
		WebElement country = driver.findElement(By.xpath("//select[@id='country']"));
		Select s7 = new Select(country);
		s7.selectByValue("Argentina");
		
		//driver.findElement(By.className("recaptcha-checkbox-border")).click();
		
		//driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		
	}
	
	@Test(priority=3)
	public void gender()
	{
		driver.findElement(By.id("female")).isEnabled();
		
	}
	
	
	@AfterTest
	public void quit() 
	{
		//driver.quit();
	}
}
