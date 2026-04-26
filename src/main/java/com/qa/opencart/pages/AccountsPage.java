package com.qa.opencart.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AccountsPage {

  private WebDriver driver;
	
	public AccountsPage(WebDriver driver) {
		this.driver=driver;
	}
	
	private  By headers = By.cssSelector("div#content > h2");
	private  By search = By.name("search");
	private  By logoutlink = By.linkText("Logout");
	private  By searchIcon = By.cssSelector("div#search button");
	
	public String getAccPageTitle() {
		String title=driver.getTitle();
		System.out.println("Acc page title :"+title);
		return title;
	}

	
	public String getAccPageURL() {
		String url=driver.getCurrentUrl();
		System.out.println("login page title :"+url);
		return url;
	}

	public boolean isLogoutLinkExist() {
		return driver.findElement(logoutlink).isDisplayed();
	}
	
	public List<String> getAccPageHeaders() {
		List<WebElement> headerList = driver.findElements(headers);
		List<String> headerValList = new ArrayList<String>();
		for (WebElement e : headerList) {
			String text = e.getText();
			headerValList.add(text);
		}
		
		return headerValList;
	}
	
	public boolean isSearchExist() {
		return driver.findElement(search).isDisplayed();
	}

	
	public SearchResultPage doSearch(String searchKey) {
		System.out.println("search key: " + searchKey);
	if(isSearchExist()) {
		driver.findElement(search).sendKeys(searchKey);
		driver.findElement(searchIcon).click();
		return new SearchResultPage(driver);
	}
	else {
		System.out.println("search result page is not available");
		return null;
	}
	}
	
	
}
