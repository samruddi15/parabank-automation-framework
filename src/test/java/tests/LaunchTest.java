package tests;

import org.testng.annotations.Test;

import base.BaseTest;


public class LaunchTest extends BaseTest {
	
	@Test
	public void launchSite()
	{
		System.out.println("Title"+driver.getTitle());
	}

}
