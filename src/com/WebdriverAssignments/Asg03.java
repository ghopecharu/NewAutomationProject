package com.WebdriverAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Asg03 {
	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
	    driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
	    
	    WebElement username= driver.findElement(By.id("txtCustomerID"));
	    username.sendKeys("Charulata");
	    WebElement password= driver.findElement(By.id("txtPassword"));
	    password.sendKeys("Charulata123");
	    WebElement LoginBtn= driver.findElement(By.id("Butsub"));
	    LoginBtn.click();
	    
		
		
	}

}
