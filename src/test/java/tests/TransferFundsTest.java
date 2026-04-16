package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

import base.BaseTest;
import pages.LoginPage;
import pages.TransferFunds;
import pages.AccountsOverviewPage;
import utils.ConfigReader;
import api.AccountApi;

public class TransferFundsTest extends BaseTest{
	
	@Test
	public void verifyTransferFlow() throws InterruptedException
	{
		
		test.info("Starting Transfer Funds Test");
		
		
		LoginPage loginPage = new LoginPage(driver);
		AccountsOverviewPage accountPage = new AccountsOverviewPage(driver);
		TransferFunds transferPage = new TransferFunds(driver);
		AccountApi api = new AccountApi();
		
		System.out.println("URL before login: " + driver.getCurrentUrl());
		driver.manage().deleteAllCookies();
		driver.navigate().refresh();
		// Ensure we are on the login page
		if (!driver.getTitle().toLowerCase().contains("login") && !driver.getPageSource().toLowerCase().contains("customer login")) {
			driver.get(ConfigReader.get("url"));
			System.out.println("Navigated to login page: " + driver.getCurrentUrl());
		}
		
		loginPage.login("jamesCamroon","james5629");
		test.pass("Login Succesful");

		System.out.println("Page title after login: " + driver.getTitle());
		if (!driver.getTitle().contains("Accounts Overview")) {
			System.out.println("Login failed or did not reach Accounts Overview page.");
			try {
				String errorMsg = driver.findElement(By.xpath("//span[@class='error' or contains(@class,'error')] | //p[@class='error' or contains(@class,'error')] | //div[@class='error' or contains(@class,'error')] | //font[@color='red']")).getText();
				System.out.println("Login error message: " + errorMsg);
			} catch (Exception e) {
				System.out.println("No visible error message after login.");
			}
			System.out.println("Page source after login:\n" + driver.getPageSource().substring(0, Math.min(2000, driver.getPageSource().length())));
			Assert.fail("Login did not reach Accounts Overview page. See console for details.");
		}
		
		Assert.assertTrue(driver.getTitle().contains("Accounts Overview"));
		
		String accountNumber = accountPage.getAccountNumber();
		test.info("Capture account number"+accountNumber);
		
		
		double balanceBefore = api.getAccountBalance(accountNumber);
		test.info("Balance before transfer: "+balanceBefore);
		
		System.out.println("Account Number: "+accountNumber);
		System.out.println("Balance Before: "+balanceBefore);
		
		accountPage.clickTransferFunds();
		
		String amount = "200";
		transferPage.enterAmount(amount);
		transferPage.selectFromAccount(accountNumber);
		transferPage.selectToAccount(accountNumber);
		transferPage.clickTransfer();
		test.pass("Transfer completed");
		
		Thread.sleep(2000); // temporary for debug

		System.out.println("Current URL: " + driver.getCurrentUrl());
		System.out.println("Page Source contains success? " + 
		    driver.getPageSource().contains("Transfer Complete!"));
		
		String successMessage = transferPage.getSuccessMessage();
		test.info("Success message: "+successMessage);
		Assert.assertTrue(successMessage.contains("Transfer Complete"), "Transfer Failed. Actual message: " + successMessage);
		
		
	}

}