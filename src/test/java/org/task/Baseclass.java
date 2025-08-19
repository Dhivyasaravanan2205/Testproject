package org.task;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass {
	
    public static WebDriver driver;
	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		ChromeDriver cd=new ChromeDriver();
		cd.addArguments("---start-maximized");
		
	}
public static void urlLaunch(String url) {
	driver.get(url);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
}

public static void click(WebElement element) {
	element.click();
}

public static String title() {
	String title=driver.getTitle();
	return title;
}
}
