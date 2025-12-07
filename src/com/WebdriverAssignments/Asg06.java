package com.WebdriverAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Asg06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
	    driver.get("https://www.facebook.com");
		
		
		WebElement email = driver.findElement(By.className("inputtext _55r1 _6luy"));
		email.sendKeys("test@gmail.com");
		WebElement password = driver.findElement(By.className("inputtext _55r1 _6luy _9npi"));
		password.sendKeys("test@123");
		WebElement loginBtn =driver.findElement(By.className("_42ft _4jy0 _6lth _4jy6 _4jy1 selected _51sy"));
			loginBtn.click();
	
	}

}
