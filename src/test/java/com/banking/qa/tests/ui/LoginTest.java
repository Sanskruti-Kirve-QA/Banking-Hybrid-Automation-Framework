	package com.banking.qa.tests.ui;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.banking.qa.base.BaseTest;
import com.banking.qa.pages.LoginPage;
import com.banking.qa.pages.RegisterPage;
import com.banking.qa.utils.ConfigReader;
import org.openqa.selenium.By;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginTest extends BaseTest
{
	@Test(priority=1)
	public void verifyValidLogin()
	{
		//Generate a new unique user on every run so DB resets would never break the run
		String uniqueUser="qauser"+System.currentTimeMillis();
		String password=ConfigReader.getProperty("password");
	
		//1. Register fresh user and log out
		RegisterPage registerPage=new RegisterPage(driver);	
		registerPage.registerNewUser(uniqueUser, password);
		registerPage.logout();
		
		//2.Log back in using newly created user
		LoginPage loginPage= new LoginPage(driver);
		loginPage.login(uniqueUser,password);

		String title=loginPage.getPageTitle();
		System.out.println("Page Title After Login:"+title);
		
		if(title.contains("Error"))
		{
			String serverError=driver.findElement(By.className("error")).getText();
			System.out.println("Parabank Screen Message"+serverError);
		}
		
		Assert.assertTrue(title.contains("Accounts Overview"),"Login Failed! Actual title" +title);
	}
	
	@DataProvider(name="invalidLoginData")
	public Object[][] getInvalidLoginData()
	{
		return new Object[][] 
				{
					{"unknownUser99","wrongPass123","The username and password could not be verified."},
					{"","","Please enter a username and password."},
					{"dave","","Please enter a username and password."}
				};
	}
	
	@Test(priority=2, dataProvider="invalidLoginData" )
	public void verifyInvalidLogin(String username, String password, String expectedError)
	{
		//Trying to log in with invalid credentials
		LoginPage loginPage= new LoginPage(driver);
		loginPage.login(username,password);
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));		
		String actualError=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#rightpanel p.error, #leftpanel p.error, p.error"))).getText().trim();		
				
		System.out.println("Negative Test ["+username+"/"+password+"]"+actualError);
		Assert.assertEquals(actualError,expectedError,"Error messages do not match");		
	}

}
