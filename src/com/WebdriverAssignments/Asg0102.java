package com.WebdriverAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Asg0102 {

	public static void main(String[] args) {
		
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		driver.manage().window().maximize();
		driver.getPageSource();
		
	//Asignment01:
		
		System.out.println(driver.getPageSource());
		
   //Assignment02: 
		
		WebElement username = driver.findElement(By.name("txtCustomerID"));
		username.sendKeys("Charulata");
		WebElement password = driver.findElement(By.name("txtPassword"));
		password.sendKeys("Charulata123");
		
		WebElement LoginBtn = driver.findElement(By.name("Butsub"));
		LoginBtn.click();
		
		
		
		
		
		
	}

}
