package freecrmtestcases;

import java.io.IOException;
import java.lang.reflect.Method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import atu.testrecorder.ATUTestRecorder;
import atu.testrecorder.exceptions.ATUTestRecorderException;
import freecrm.util.utils;
import freecrmBase.freecrmBase;

public class contactPageTest extends freecrmBase {

	public contactPageTest() throws IOException {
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
	
	@DataProvider
	public Object[][] testData() throws IOException {
		Object data[][] = utils.getDataFromExcel("contactpage");
		
		return data;
	}
	
	
	
	@Test (dataProvider = "testData")
	public void addContact(String fName, String lName, String comp, String dept) {
		
		driver.switchTo().frame("mainpanel");
		WebElement contacts = driver.findElement(By.xpath("//a[normalize-space()='Contacts']"));
		Actions action = new Actions(driver);
		action.moveToElement(contacts).build().perform();
		WebElement newContacts = driver.findElement(By.xpath("//a[normalize-space()='New Contact']"));
		newContacts.click();
		
		WebElement firstName = driver.findElement(By.id("first_name"));
		WebElement lastName = driver.findElement(By.id("surname"));
		WebElement company = driver.findElement(By.name("client_lookup"));
		WebElement department = driver.findElement(By.id("department"));
		
		firstName.sendKeys(fName);
	    lastName.sendKeys(lName);
	    company.sendKeys(comp);
	    department.sendKeys(dept);
		
		WebElement save = driver.findElement(By.xpath("//input[@value='Save']"));
		save.click();
	}
	

}
