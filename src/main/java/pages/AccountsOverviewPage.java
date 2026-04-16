package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;


public class AccountsOverviewPage extends BasePage {
	
	
	
	public AccountsOverviewPage(WebDriver driver)
	{
		super(driver);
	}
	
	By accountNumber = By.xpath("//table[@id='accountTable']/tbody/tr[1]/td[1]/a");
	By balance = By.xpath("//table[@id='accountTable']/tbody/tr[1]/td[2]");
	By transerFundsLink =  By.linkText("Transfer Funds");
	
	public String getAccountNumber() {

		try {
			return wait.waitForPresence(accountNumber).getText();
		} catch (Exception e) {
			System.out.println("Account number element not found. Page title: " + driver.getTitle());
			System.out.println("Page source snippet: " + driver.getPageSource().substring(0, Math.min(1000, driver.getPageSource().length())));
			throw new RuntimeException("Account number element not found on Accounts Overview page.", e);
		}
	}
	
	public String getBalance()
	{

		try {
			return wait.waitForPresence(balance).getText();
		} catch (Exception e) {
			System.out.println("Balance element not found. Page title: " + driver.getTitle());
			System.out.println("Page source snippet: " + driver.getPageSource().substring(0, Math.min(1000, driver.getPageSource().length())));
			throw new RuntimeException("Balance element not found on Accounts Overview page.", e);
		}
	}
	
	public void clickTransferFunds()
	{
		driver.findElement(transerFundsLink).click();
	}
	
	

}