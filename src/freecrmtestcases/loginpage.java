package freecrmtestcases;
import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


import atu.testrecorder.ATUTestRecorder;
import atu.testrecorder.exceptions.ATUTestRecorderException;
import freecrm.util.utils;
import freecrmBase.freecrmBase;


public class loginpage extends freecrmBase{
	
	public loginpage() throws IOException {
		super();
		
	}
	
	@Parameters ({"browser"})
	@BeforeMethod 
	public void setUp(String browser , Method method) throws ATUTestRecorderException {
		initialization(browser);
		recorder = new ATUTestRecorder("C:\\Users\\RaghadAlabdali\\eclipse-workspace\\MyFirstProject\\vedio", method.getName(), false);
        recorder.start();
		
	}
	
	@AfterMethod 
	public void tearDown(Method method) throws IOException, ATUTestRecorderException {
		utils.takeSnapshots(method.getName());
	    driver.quit();
		recorder.stop();

	}
	
	@Test(priority = 1 )
	public void titleTest() throws IOException{
		
		
		String expectedResult = "Free CRM software for customer relationship management, sales, and support";
		String actualResult = driver.getTitle();
		System.out.println(actualResult);
		Assert.assertEquals(actualResult, expectedResult);
		
	
	}
	@Test(priority = 2)
	public void urlCheck() throws IOException {
		

		String expectedResult = "https://classic.crmpro.com/";
		String actualResult = driver.getCurrentUrl();
		System.out.println(actualResult);
		Assert.assertEquals(actualResult, expectedResult);
		
}
	
	@Test(priority = 3)
	public void logoTest() {
		
		
		WebElement Logo = driver.findElement(By.xpath("//img[@alt='Free CRM Software for customer relationship management, sales and support']"));

		boolean expectedResult = true;
		boolean actualResult = Logo.isDisplayed();
		System.out.println(actualResult);
		Assert.assertEquals(actualResult, expectedResult);
		
	}
	
	@Test(priority = 4)
	public void loginTest() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement loginTextBox = driver.findElement(By.name("username"));
		WebElement passwordTextBox = driver.findElement(By.name("password"));
		WebElement loginButton = driver.findElement(By.xpath("//input[@value='Login']"));
		
		loginTextBox.sendKeys(prop.getProperty("userName"));
		passwordTextBox.sendKeys(prop.getProperty("password"));
		loginButton.click();
	    wait.until(ExpectedConditions.titleContains("CRMPRO"));

		String expectedResult = "CRMPRO";
		String actualResult = driver.getTitle();	
		System.out.println("Actual title: " + actualResult);

		System.out.println(actualResult);
		Assert.assertEquals(actualResult, expectedResult);
		
	}

	
}
