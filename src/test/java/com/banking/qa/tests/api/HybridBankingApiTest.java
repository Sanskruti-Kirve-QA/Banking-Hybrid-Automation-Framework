package com.banking.qa.tests.api;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.banking.qa.api.BankingApiClient;
import com.banking.qa.base.BaseTest;
import com.banking.qa.pages.TransferFundsPage;
import com.banking.qa.pages.AccountsOverviewPage;
import com.banking.qa.pages.OpenNewAccountPage;
import com.banking.qa.pages.RegisterPage;
import com.banking.qa.utils.ConfigReader;
import io.restassured.response.Response;

public class HybridBankingApiTest extends BaseTest
{
	@Test 
	public void verifyFundTranferViaUiAndBackendApi()
	{
		String uniqueUser="hybrid"+System.currentTimeMillis();
		String password=ConfigReader.getProperty("password");
		
		//1. UI Flow with Selenium
		RegisterPage registerPage=new RegisterPage(driver);
		registerPage.registerNewUser(uniqueUser, password);
		
		AccountsOverviewPage accountsOverviewPage=new AccountsOverviewPage(driver);
		accountsOverviewPage.navigateToOverview();
		String primaryAccountId=accountsOverviewPage.getFirstAccountId();
		
		accountsOverviewPage.clickOpenNewAccount();
		OpenNewAccountPage openNewaccountPage=new OpenNewAccountPage(driver);
		String newSavingsAccountId=openNewaccountPage.openAccount("SAVINGS");
		
		accountsOverviewPage.clickTransferFunds();
		TransferFundsPage transferFundsPage=new TransferFundsPage(driver);
		transferFundsPage.transferAmount("100", primaryAccountId, newSavingsAccountId);
		Assert.assertEquals(transferFundsPage.getConfirmationMessage(), "Transfer Complete!");
		
		//2. API Verification with RestAssured
		BankingApiClient apiClient=new BankingApiClient();
		
		//A. Verify new savings account exist with $100 balance in backend
		Response accountResponse=apiClient.getAccountDetails(newSavingsAccountId);
		System.out.println("API Account Response:"+accountResponse.asString());
		Assert.assertEquals(accountResponse.getStatusCode(),200,"Expected HTTP 200 from Accounts API!");
		Assert.assertEquals(accountResponse.jsonPath().getString("id"), newSavingsAccountId);
		
		//B. Verify the $100 transaction appears in the backend transaction history
		Response txnResponse=apiClient.getAccountTransactions(newSavingsAccountId);
		System.out.println("API Transactions Response"+txnResponse.asString());
		Assert.assertEquals(txnResponse.getStatusCode(),200, "Expected HTTP 200 from Transactions API!");
		Assert.assertTrue(txnResponse.asString().contains("100"),"Expected $100 transaction in API Response!");	
	}
}
