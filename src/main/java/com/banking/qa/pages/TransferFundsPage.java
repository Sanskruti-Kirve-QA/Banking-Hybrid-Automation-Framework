package com.banking.qa.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


public class TransferFundsPage 
{
	private WebDriver driver;
	private WebDriverWait wait;
	
	private By amountField=By.id("amount");
	private By fromAccountDropdown=By.id("fromAccountId");
	private By toAccountDropdown=By.id("toAccountId");
	private By transferButton=By.xpath("//input[@value='Transfer']");
	private By transferCompleteHeader=By.xpath("//div[@id='showResult']/h1[@class='title']");
	
	public TransferFundsPage(WebDriver driver)
	{
		this.driver=driver;
		this.wait=new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	
	public void transferAmount(String amount, String fromAccountId,String toAccountId )
	{
		//locates the amount field and fills it with the amount
		wait.until(ExpectedConditions.visibilityOfElementLocated(amountField)).sendKeys(amount);
		
		//wait until drop down actually has more that 0 elements loaded
		wait.until(d->new Select(d.findElement(fromAccountDropdown)).getOptions().size() > 0);
		wait.until(d->new Select(d.findElement(toAccountDropdown)).getOptions().size() > 0);
		
		
		Select fromSelect=new Select(driver.findElement(fromAccountDropdown));
		Select toSelect=new Select(driver.findElement(toAccountDropdown));
		
		fromSelect.selectByVisibleText(fromAccountId);
		toSelect.selectByVisibleText(toAccountId);
		
		driver.findElement(transferButton).click();
	}
	public String getConfirmationMessage()
	{
		return wait.until(ExpectedConditions.visibilityOfElementLocated(transferCompleteHeader)).getText();
	}
}


	
	
