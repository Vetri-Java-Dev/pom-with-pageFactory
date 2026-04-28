package com.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage extends BasePage {
	
	public DashboardPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//h6")
	WebElement dashboard;
	
	public String getHomePageTitle() {
		return dashboard.getText();
	}
}
