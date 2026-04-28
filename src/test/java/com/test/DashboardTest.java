package com.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.page.DashboardPage;
import com.page.LoginPage;

public class DashboardTest extends BaseTest{

	private LoginPage loginPage;
	private DashboardPage dashboardPage; 

	@Test(dataProvider="testData",dataProviderClass=DataProviderForOrangeHRM.class)
	public void DashboardTest(String userName,String password) {
		
		loginPage = new LoginPage(driver);
		dashboardPage = new DashboardPage(driver);

		loginPage.login(userName, password);

		Assert.assertEquals(dashboardPage.getHomePageTitle(), "Dashboard");
	}


}
