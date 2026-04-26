package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	private WebDriver driver;
	
	private By emilId=By.id("input-email");
	private By password=By.id("input-password");
	private By loginBtn=By.xpath("//input[@value='Login']");
	private By forgotPwdLink=By.linkText("Forgotten Password");
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public String getLoginPageTitle() {
		String title=driver.getTitle();
		System.out.println("login page title :"+title);
		return title;
	}
	
	public String getLoginPageURL() {
		String url=driver.getCurrentUrl();
		System.out.println("login page title :"+url);
		return url;
	}
	
	public boolean checkForgotPwdLinkExist() {
		return driver.findElement(forgotPwdLink).isDisplayed();
	}
	
	public AccountsPage doLogin(String username,String pwd) {
		driver.findElement(emilId).sendKeys(username);
		driver.findElement(password).sendKeys(pwd);
		driver.findElement(loginBtn).click();
		
		return new AccountsPage(driver);
//		 String title=driver.getTitle();
//		 System.out.println("acc page title :"+title);
//		return title;
	}
}
