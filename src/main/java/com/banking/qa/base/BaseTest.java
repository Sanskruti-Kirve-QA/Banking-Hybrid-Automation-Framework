package com.banking.qa.base;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.banking.qa.utils.ConfigReader;

public class BaseTest {
		protected WebDriver driver;
		
		@BeforeMethod
		
		public void setUp()
		{
			ChromeOptions options=new ChromeOptions();
			
			if(Boolean.parseBoolean(ConfigReader.getProperty("headless")))
			{
				options.addArguments("--headless=new");
			}
			
			driver= new ChromeDriver(options);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(ConfigReader.getProperty("baseUrl"));
			
			handleCookies();
		}
		
		private void handleCookies()
		{
			try 
			{
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				
				//This code matches the common cookie btns like accept, accept all or allow all and then clicks it.
				WebElement acceptBtn=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'accept') or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'allow')]")));
				acceptBtn.click();	
			}
			catch(Exception e) 
			{
				//If no cookie prompt appears, continue.
			}
			
		}		
		
		@AfterMethod
		public void shutDown()
		{
			if(driver != null)
			{
				driver.quit();
			}
		}
		
	
}
