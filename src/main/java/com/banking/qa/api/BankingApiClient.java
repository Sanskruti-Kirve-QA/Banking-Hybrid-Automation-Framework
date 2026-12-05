package com.banking.qa.api;

import static io.restassured.RestAssured.given;
import com.banking.qa.utils.ConfigReader;
import io.restassured.response.Response;

public class BankingApiClient
{
	private String baseUri;
	
	public BankingApiClient()
	{
		//String configuredUrl = ConfigReader.getProperty("apiBaseUrl");
       // this.baseUri = (configuredUrl != null && configuredUrl.contains("parabank.parasoft.com"))
         //       ? configuredUrl.trim()
           //     : "https://"+"parabank"+"://";
		
		// "https://parabank.parasoft.com"+"://";
		
		this.baseUri =ConfigReader.getProperty("apiBaseUrl");
	}
	
	public Response getAccountDetails(String accountId)
	{
		return given()
				.baseUri(baseUri)
				.header("Accept","application/json")
				.pathParam("accountId",accountId)
				.log().all()
			.when()
				.get("/accounts/{accountId}")
			.then()
				.log().all()
				.extract().response();		
	}
	public Response getAccountTransactions(String accountId)
	{
		return given()
				.baseUri(baseUri)
				.header("Accept","application/json")
				.pathParam("accountId", accountId)
				.log().all()
			.when()
				.get("/accounts/{accountId}/transactions")
			.then()
				.log().all()
				.extract().response();
	}
}
