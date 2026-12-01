package com.banking.qa.tests.ui;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.banking.qa.base.BaseTest;
import com.banking.qa.pages.AccountsOverviewPage;
import com.banking.qa.pages.OpenNewAccountPage;
import com.banking.qa.pages.RegisterPage;
import com.banking.qa.pages.TransferFundsPage;
import com.banking.qa.utils.ConfigReader;

public class BankingFlowTest extends BaseTest
{
	@Test
	public void openAccountAndFundTransferFlow()
	{
		String uniqueUser="banker"+System.currentTimeMillis();
		String password=ConfigReader.getProperty("password");
		
		//1. Register new Customer
		RegisterPage registerPage=new RegisterPage(driver);
		registerPage.registerNewUser(uniqueUser, password);
		
		//2.Check the existing account(newly created) appears on the Accounts Overview Page
		AccountsOverviewPage accountsOverviewPage=new AccountsOverviewPage(driver);
		accountsOverviewPage.navigateToOverview();
		String primaryAccountId=accountsOverviewPage.getFirstAccountId();
		String initialBalance=accountsOverviewPage.getFirstAccountBalance();
		System.out.println("Primary Account: "+primaryAccountId+"& Balance :"+initialBalance);
		
		//3.Open a new Savings account
		accountsOverviewPage.clickOpenNewAccount();
		OpenNewAccountPage newAccountPage= new OpenNewAccountPage(driver);
		String newSavingsAccountId=newAccountPage.openAccount("SAVINGS");
		System.out.println("New Savings Account created"+newSavingsAccountId);
		Assert.assertEquals(newAccountPage.getConfirmationText(),"Account Opened!" );
		
		//4.Transfer $100 from Primary Account to New Savings Account
		accountsOverviewPage.clickTransferFunds();
		TransferFundsPage transferFundsPage=new TransferFundsPage(driver);
		transferFundsPage.transferAmount("100", primaryAccountId, newSavingsAccountId);
		
		String transferResult=transferFundsPage.getConfirmationMessage();
		System.out.print("Transfer Result"+transferResult);
		Assert.assertEquals(transferResult, "Transfer Complete!");
		
	}
}
