package com.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(name="username")
	WebElement userName;
	
	@FindBy(name="password")
	WebElement password;
	
	@FindBy(xpath="//h5")
	WebElement loginText;
	
	@FindBy(xpath="//button[text()=\" Login \"]")
	WebElement loginButton;
	
	public void setUserName(String name) {
		userName.sendKeys(name);
	}
	
	public void setPassword(String pass) {
		password.sendKeys(pass);
	}
	
	public void clickLogin() {
		loginButton.click();
	}
	
	public String getLoginText() {
		return loginText.getText();
	}
	
	public void login(String strUserName,String strPassword) {
		setUserName(strUserName);
		setPassword(strPassword);
		clickLogin();
	}
	
}
