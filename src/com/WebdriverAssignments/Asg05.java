package com.WebdriverAssignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Asg05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
	    driver.get("https://www.echotrak.com/Login.aspx?ReturnUrl=%2f");
		
		
		WebElement username = driver.findElement(By.className("form-control"));
		username.sendKeys("Charulata");
		WebElement password = driver.findElement(By.id("txtPassword"));
		password.sendKeys("Charulata123");
		WebElement loginBtn =driver.findElement(By.id("Butsub"));
			loginBtn.click();
			WebElement Errormsg= driver.findElement(By.className("error"));
			
		System.out.println("Error Message:" + Errormsg.getText());
		driver.close();

	}

}
