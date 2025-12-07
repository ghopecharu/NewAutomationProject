package com.WebdriverAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Asg04 {
	public static void main(String[] args) {
		
	
	WebDriver driver =new ChromeDriver();
	driver.get("https://www.google.com/");
	
	//.get("https://www.google.com/");
	driver.manage().window().maximize();
	
	WebElement Search = driver.findElement(By.className("gLFyf"));
	Search.sendKeys("Pattankodoli Yatra");
	Search.sendKeys(Keys.ENTER);
	
	}
}
