package com.banking.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage
{
	private WebDriver driver;
	
	private By registerLink=By.linkText("Register");
	private By firstNameField=By.id("customer.firstName");
	private By lastNameField=By.id("customer.lastName");
	private By addressField=By.id("customer.address.street");
	private By cityField=By.id("customer.address.city");
	private By stateField=By.id("customer.address.state");
	private By zipCodeField=By.id("customer.address.zipCode");
	private By phoneField=By.id("customer.phoneNumber");
	private By ssnField=By.id("customer.ssn");
	private By usernameField=By.id("customer.username");
	private By passwordField=By.id("customer.password");
	private By confirmPasswordField=By.id("repeatedPassword");
	private By registerButton=By.xpath("//input[@value='Register']");
	private By logoutLink=By.linkText("Log Out");
	
	public RegisterPage(WebDriver driver) 
	{
		this.driver=driver;
	}
	
	public void registerNewUser(String username,String password)
	{
		driver.findElement(registerLink).click();
		driver.findElement(firstNameField).sendKeys("Dave");
		driver.findElement(lastNameField).sendKeys("Tester");
		driver.findElement(addressField).sendKeys("123 Banking Street");
		driver.findElement(cityField).sendKeys("Mumbai");		
		driver.findElement(stateField).sendKeys("MH");
		driver.findElement(zipCodeField).sendKeys("400001");
		driver.findElement(phoneField).sendKeys("9876543210");
		driver.findElement(ssnField).sendKeys("9876-543-21");
		driver.findElement(usernameField).sendKeys(username);
		driver.findElement(passwordField).sendKeys(password);
		driver.findElement(confirmPasswordField).sendKeys(password);
		driver.findElement(registerButton).click();		
	}
	
	public void logout()
	{
		driver.findElement(logoutLink).click();
	}
}
	

