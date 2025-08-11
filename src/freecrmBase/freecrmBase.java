package freecrmBase;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;

import atu.testrecorder.ATUTestRecorder;
import freecrm.util.WebListener;

public class freecrmBase {
	
	public static WebDriver driver;
	public static Properties prop;
	public static ATUTestRecorder recorder;
	
	public freecrmBase() throws IOException {
		
		prop = new Properties();
		FileInputStream fis = new FileInputStream("C:\\Users\\RaghadAlabdali\\eclipse-workspace\\MyFirstProject\\src\\freecrm\\config\\config.properties");
		prop.load(fis);
	}
	
	
	
	public static void initialization (String browser) {
		
		if (browser.equalsIgnoreCase("chrome")) {
			
			System.setProperty("webdriver.chrome.driver","C:\\Users\\RaghadAlabdali\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			driver = new ChromeDriver();
		}
		else if (browser.equalsIgnoreCase("microsoftedge")) {
	        System.setProperty("webdriver.edge.driver", "C:\\Users\\RaghadAlabdali\\Downloads\\edgedriver_win64 (1)\\msedgedriver.exe");
	        driver = new EdgeDriver();
		}
		
		

	    WebListener webListener = new WebListener();
	    driver = new EventFiringDecorator<>(webListener).decorate(driver);
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	    driver.get(prop.getProperty("URL"));
	}
	}


