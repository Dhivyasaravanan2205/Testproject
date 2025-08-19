package org.test;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass {
	
	public static WebDriver driver;
    public static WebDriver ChromeBrowser() {
    WebDriverManager.chromedriver().setup();
	 driver=new ChromeDriver();
		return driver;
		
	}
    
    public static void urllaunch(String url) {
    	driver.get(url);
    	driver.manage().window().maximize();
    }
    
    public static void implicitwait(int secs) {
    	driver.manage().timeouts().implicitlyWait(secs, TimeUnit.SECONDS);
    }
    
    public static void sendkeys(WebElement element,String value) {
    element.sendKeys(value);}
    
    public static void click(WebElement element) {
    	element.click();
    }
    	
    	public static String CurrentUrl() {
    		String url= driver.getCurrentUrl();
    		return url;
    	}
    	
    	public static String title() {
    		return driver.getTitle();
    	
    	}
    public static void close() {
    	 driver.quit();


	}

}
