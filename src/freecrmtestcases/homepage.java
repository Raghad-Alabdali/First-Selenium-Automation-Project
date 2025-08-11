package freecrmtestcases;
import java.io.IOException;
import java.lang.reflect.Method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import atu.testrecorder.ATUTestRecorder;
import atu.testrecorder.exceptions.ATUTestRecorderException;
import freecrm.util.utils;
import freecrmBase.freecrmBase;



public class homepage extends freecrmBase{
	

	
	public homepage() throws IOException {
		super();
		
	}
	
	@Parameters ({"browser"})
	@BeforeMethod 
	public void login (String browser, Method method) throws ATUTestRecorderException {
		
		initialization(browser);
		recorder = new ATUTestRecorder("C:\\Users\\RaghadAlabdali\\eclipse-workspace\\MyFirstProject\\vedio", method.getName(), false);
        recorder.start();
	
		WebElement loginTextBox = driver.findElement(By.name("username"));
		WebElement passwordTextBox = driver.findElement(By.name("password"));
		WebElement loginButton = driver.findElement(By.xpath("//input[@value='Login']"));
		loginTextBox.sendKeys(prop.getProperty("userName"));
		passwordTextBox.sendKeys(prop.getProperty("password"));
		loginButton.click();
	
	}
	
	@AfterMethod 
	public void tearDown(Method method) throws IOException, ATUTestRecorderException {
		utils.takeSnapshots(method.getName());
	    driver.quit();
		recorder.stop();

	}
	
	
	@Test (priority = 5)
	public void clickOnContacts() {
		
		driver.switchTo().frame("mainpanel");
		
		WebElement contacts = driver.findElement(By.xpath("//a[normalize-space()='Contacts']"));
		contacts.click();
		WebElement status = driver.findElement(By.xpath("//td[normalize-space()='Status']"));
		boolean actualResult =  status.isDisplayed();
		Assert.assertTrue(actualResult, "not displayed");
		
		
		
		
		
	}
	
	@Test  (priority = 6 )
	public void clickOnDeals() {
		
		driver.switchTo().frame("mainpanel");
		
		WebElement deals = driver.findElement(By.xpath("//a[normalize-space()='Deals']"));
		deals.click();
		WebElement keyWord = driver.findElement(By.xpath("//td[normalize-space()='Keyword']"));
		boolean actualResult = keyWord.isDisplayed();
		Assert.assertTrue(actualResult, "not displayed");
	}
	
	
	@Test  (priority = 7)
	public void clickOnTasks() {
		
		driver.switchTo().frame("mainpanel");
		WebElement tasks = driver.findElement(By.xpath("//a[normalize-space()='Tasks']"));
		tasks.click();
		WebElement keyWord = driver.findElement(By.xpath("//td[normalize-space()='Keyword']"));
		boolean actualResult = keyWord.isDisplayed();
		Assert.assertTrue(actualResult, "not displayed");
		
		
		
	}
	
	
	
		
		
	}
	
	
	
	
	
	


