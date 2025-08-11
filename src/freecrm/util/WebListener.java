package freecrm.util;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.events.WebDriverListener;

public class WebListener implements WebDriverListener {
	@Override
    public void beforeGet(WebDriver driver, String url) {
        System.out.println("Before navigating to: '" + url + "'");
    }
	
	 @Override
	    public void afterGet(WebDriver driver, String url) {
	        System.out.println("Navigated to: '" + url + "'");
	    }

	    @Override
	    public void beforeClick(WebElement element) {
	        System.out.println("Trying to click on: " + element);
	    }

	    @Override
	    public void afterClick(WebElement element) {
	        System.out.println("Clicked on: " + element);
	    }

   
}
