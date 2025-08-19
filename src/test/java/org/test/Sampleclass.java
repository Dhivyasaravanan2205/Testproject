package org.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Sampleclass extends Baseclass{

	public static void main(String[] args) {

		WebDriver driver=ChromeBrowser();
		urllaunch("https://www.facebook.com/");
		
		implicitwait(10);
		
		WebElement txtusername=driver.findElement(By.id("email"));
		sendkeys(txtusername,"dhivya");
		
		WebElement txtuserpwd=driver.findElement(By.id("pass"));
		sendkeys(txtuserpwd,"12345");
		
		WebElement btnlogin=driver.findElement(By.name("login"));
		click(btnlogin);
	}
	
	

}
