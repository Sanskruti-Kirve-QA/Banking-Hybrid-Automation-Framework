package com.banking.qa.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OpenNewAccountPage 
{
	private WebDriver driver;
	private WebDriverWait wait;
	
	private By accountTypeDropdown=By.id("type");
	private By fromAccountDropdown=By.id("fromAccountId");
	private By openNewAccountButton=By.xpath("//input[@value='Open New Account']");
	private By accountOpenedHeader=By.xpath("//div[@id='openAccountResult']/h1[@class='title']");
	private By newAccountIdLink=By.id("newAccountId");
	
	public OpenNewAccountPage(WebDriver driver)
	{
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(10));		
	}
	
	public String openAccount(String accountType)
	{
		//Locating the drop down for account type as "Checking" or "Savings"
		Select typeSelect=new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(accountTypeDropdown)));
		typeSelect.selectByVisibleText(accountType);
		
		//Wait for existing source account drop down to be populated via AJAX
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector("#fromAccountId option"),0));
		Select fromSelect=new Select(driver.findElement(fromAccountDropdown));
		fromSelect.selectByIndex(0);
		
		//Locating the Open New Account button and clicking on it
		driver.findElement(openNewAccountButton).click();
		
		//Locating the Account Opened Header and returning new Account ID link
		wait.until(ExpectedConditions.visibilityOfElementLocated(accountOpenedHeader));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(newAccountIdLink)).getText();				
	}
	
	public String getConfirmationText()
	{
		return wait.until(ExpectedConditions.visibilityOfElementLocated(accountOpenedHeader)).getText();
	}
}
