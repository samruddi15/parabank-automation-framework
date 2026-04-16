package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.WaitUtils;

import java.time.Duration;

public class LoginPage extends BasePage {

	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	By username = By.name("username");
	By password = By.name("password");
	By login = By.xpath("//input[@type='submit']");
	
	public void enterUsername(String user)
	{
		wait.waitForVisibility(username);
		WebElement userField = driver.findElement(username);
		userField.clear();
		userField.sendKeys(user);
	}
	
	public void enterPassword(String pass)
	{

		wait.waitForVisibility(password);
		WebElement passField = driver.findElement(password);
		passField.clear();
		passField.sendKeys(pass);
	}
	
	public void clickLogin()
	{
		wait.waitForClickable(login);
		driver.findElement(login).click();
	}
	
	public void login(String user, String pass)
	{
		enterUsername(user);
		enterPassword(pass);
		clickLogin();
	}
}