package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import utils.WaitUtils;


public class TransferFunds extends BasePage {
	
	
	
	public TransferFunds(WebDriver driver)
	{
		super(driver);
	}
	
	
	By amount = By.id("amount");
	By fromAccount = By.id("fromAccountId");
	By toAccount = By.id("toAccountId");
	By transferButton = By.xpath("//input[@value='Transfer']");
	By successMessage = By.xpath("//h1[text()='Transfer Complete!']");
	
	public void enterAmount(String amt)
	{
		wait.waitForVisibility(amount).clear();
		wait.waitForVisibility(amount).sendKeys(amt);
	}
	 
	public void selectFromAccount(String fromAcc)
	{
	    WebElement dropdown = wait.waitForVisibility(fromAccount);
	    // Wait for at least one option to be present
	    int tries = 0;
	    while (dropdown.findElements(By.tagName("option")).size() == 0 && tries < 10) {
	        try { Thread.sleep(500); } catch (InterruptedException e) { }
	        tries++;
	    }
	    int optionCount = dropdown.findElements(By.tagName("option")).size();
	    System.out.println("From Account options found: " + optionCount);
	    if (optionCount == 0) {
	        throw new RuntimeException("No options available in From Account dropdown");
	    }
	    Select select = new Select(dropdown);
	    select.selectByIndex(0);
	}
	
	public void selectToAccount(String toAcc)
	{
	    WebElement dropdown = wait.waitForVisibility(toAccount);
	    // Wait for at least one option to be present
	    int tries = 0;
	    while (dropdown.findElements(By.tagName("option")).size() == 0 && tries < 10) {
	        try { Thread.sleep(500); } catch (InterruptedException e) { }
	        tries++;
	    }
	    int optionCount = dropdown.findElements(By.tagName("option")).size();
	    System.out.println("To Account options found: " + optionCount);
	    if (optionCount == 0) {
	        throw new RuntimeException("No options available in To Account dropdown");
	    }
	    Select select = new Select(dropdown);
	    select.selectByIndex(0);
	}
	
	public void clickTransfer()
	{
	     wait.waitForClickable(transferButton).click();;
		
	}
	
	public String getSuccessMessage() {
	   return wait.waitForVisibility(successMessage).getText();
	}
	
	
	
	
}