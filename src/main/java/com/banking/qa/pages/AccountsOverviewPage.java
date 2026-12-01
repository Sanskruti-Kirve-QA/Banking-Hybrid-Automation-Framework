package com.banking.qa.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class AccountsOverviewPage 
{
	private WebDriver driver;
	private WebDriverWait wait;
	
	private By accountsOverviewLink=By.linkText("Accounts Overview");
	private By firstAccountLink=By.cssSelector("a[href*='activity.htm?id=']");
	private By firstAccountBalance=By.xpath("//a[contains(@href,'activity.htm?id=')]/parent::td/following-sibling::td[1]");	
	private By openNewAccountLink=By.linkText("Open New Account");
	private By transferFundsLink=By.linkText("Transfer Funds");	
	
	public AccountsOverviewPage(WebDriver driver)
	{
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	
	public void navigateToOverview()
	{
		wait.until(ExpectedConditions.elementToBeClickable(accountsOverviewLink)).click();
	}
	public String getFirstAccountId()
	{
		return wait.until(ExpectedConditions.visibilityOfElementLocated(firstAccountLink)).getText();
	}
	public String getFirstAccountBalance()
	{
		return wait.until(ExpectedConditions.visibilityOfElementLocated(firstAccountBalance)).getText();
	}
	public void clickOpenNewAccount()
	{
		wait.until(ExpectedConditions.elementToBeClickable(openNewAccountLink)).click();
	}
	public void clickTransferFunds()
	{
		wait.until(ExpectedConditions.elementToBeClickable(transferFundsLink)).click();
	}
}
