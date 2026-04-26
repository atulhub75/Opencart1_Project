package com.qa.opencart.Utils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementUtil {

	private WebDriver driver;
	
	public ElementUtil(WebDriver driver) {
		this.driver=driver;
	}
	
	public  void doSendkeys(By locator,String value) {
		getElement(locator).sendKeys(value);
	}
	
	public void doClick(By locator) {
		getElement(locator).click();
	}
	
	public  WebElement getElement(By locator) {
		try {
		WebElement element= driver.findElement(locator);
		return element;
		}
		catch(NoSuchElementException e) {
			System.out.println("Element is not present on page... "+locator);
			e.printStackTrace();
			return null;
		}
	}
	
	
	
	 public  List<WebElement> getElements(By locator) {
	  	   return driver.findElements(locator);
	     }
		 
	 public  int getElementsCount(By locator) {
			 return getElements(locator).size();
		 }
	
	 public List<String> getElementsTextList(By locator) {
		 List<WebElement> eleList =getElements(locator);
		 List<String> eleTextList =new ArrayList();
		 
		 for(WebElement e:eleList) {
			 String text=e.getText();
			 if(text.length()!=0) {
				 eleTextList.add(text);
			 }
		 }
		 return eleTextList;
	 }
	 
	 public  List<String> getElementsAttributeList(By locator, String atrName) {
		 List<WebElement>atrList=getElements(locator);
		 List<String>atrValueList=new ArrayList();
		 
		 for(WebElement e:atrList) {
			 String atrValue=e.getAttribute(atrName);
			if(atrValue != null && atrValue.length() !=0) {
				atrValueList.add(atrValue);
			}
		 }
		 return atrValueList;
	 }
	 
	 public boolean doIsDisplayed(By locator) {
			try {
			boolean flag=getElement(locator).isDisplayed();
			System.out.println("Element is displayed:"+ locator);
			return flag;
			}
			catch(NoSuchElementException e) {
				System.out.println("element with locator: "+locator+  "is not displayed");
				return false;
			}
		}
	 
	 // Select dropdown utilities
	 
		public  void doSelectByIndex(By locator, int index) {
			Select select=new Select(getElement(locator));
			select.selectByIndex(index);
		}
		
		public  void doSelectByVisibleText(By locator, String visibleText) {
			Select select=new Select(getElement(locator));
			select.selectByVisibleText(visibleText);
		}
		
		public  void doSelectByValue(By locator, String value) {
			Select select=new Select(getElement(locator));
			select.selectByValue(value);
		}
		
		public  List<String> getDropdownOptionsTextList(By locator) {
			  Select countryList=new Select(driver.findElement(locator));
		        List<WebElement> countryOption=countryList.getOptions();
		        List<String> optionList=new ArrayList<String>();
		        
		        for(WebElement e:countryOption) {
		        	String text=e.getText();
		        	optionList.add(text);
		        }
		        return optionList;
		}
	 
		public  void selectValueFromDropdown(By locator, String optionText) {
			  Select countryList=new Select(driver.findElement(locator));
		         List<WebElement> countryOption=countryList.getOptions();
		         
		         for(WebElement e:countryOption) {
		        	 String text=e.getText();
		        	 if(text.equals(optionText.trim())) {
		        		 e.click();
		        		 break;
		        	 }
		         }
		}

		public  void selectValueFromDropdownWithoutSelectClass(By locator, String optionText) {
		         List<WebElement> OptionList=getElements(locator);
		         
		         for(WebElement e:OptionList) {
		        	 String text=e.getText();
		        	 if(text.equals(optionText.trim())) {
		        		 e.click();
		        		 break;
		        	 }
		         }
		}
		
		
		//******* Actions Class Utils******
		
		public  void handleParentSubMenu(By parentlocator, By childlocator) throws InterruptedException {
			Actions act=new Actions(driver);
			
			act.moveToElement(getElement(parentlocator)).perform();
			
			Thread.sleep(3000);
			doClick(childlocator);	
		}
		
		public void doDragAndDrop(By sourcelocator, By targetlocator) {
			Actions act=new Actions(driver);

			act.dragAndDrop(getElement(sourcelocator), getElement(targetlocator)).perform();
		}
		
		public  void doActionsSendkeys(By locator,String value) {
			Actions act=new Actions(driver);
			act.sendKeys(getElement(locator), value).perform();
		}
		
		public  void doActionsClick(By locator) {
			Actions act=new Actions(driver);
			act.click(getElement(locator)).perform();
		}
		
		public void level4SubMenuHandlingUsingClick(By level1,String level2, String level3,String level4) throws InterruptedException {
			doClick(level1);
			
			Actions act=new Actions(driver);
			act.moveToElement(getElement(By.linkText(level2))).perform();
			Thread.sleep(1000);
			act.moveToElement(getElement(By.linkText(level3))).perform();
			Thread.sleep(1000);
			doClick(By.linkText(level4));
		}
		
		public void level4SubMenuHandlingUsingClick(By level1,By level2, By level3,By level4) throws InterruptedException {
			doClick(level1);
			
			Actions act=new Actions(driver);
			act.moveToElement(getElement(level2)).perform();
			Thread.sleep(1000);
			act.moveToElement(getElement(level3)).perform();
			Thread.sleep(1000);
			doClick(level4);
		}
		
		public void level4SubMenuHandlingUsingMouseHour(By level1,By level2, By level3,By level4) throws InterruptedException {
	
			Actions act=new Actions(driver);
			act.moveToElement(getElement(level1)).perform();
			Thread.sleep(1000);
			act.moveToElement(getElement(level2)).perform();
			Thread.sleep(1000);
			act.moveToElement(getElement(level3)).perform();
			Thread.sleep(1000);
			doClick(level4);
		}
		
		
		
		//****Wait Method*********
		
		
		public  WebElement waitForElementPresence(By locator, int timeOut) {
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		      return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		}
		
		
		public  WebElement waitForElementVisible(By locator, int timeOut) {
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		      return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		}
		
		
		public  WebElement waitForElementVisible(By locator,int timeOut,int intervalTime) {
	        Wait<WebDriver> wait=new FluentWait<WebDriver>(driver)
	                .withTimeout(Duration.ofSeconds(timeOut))
	                .pollingEvery(Duration.ofSeconds(intervalTime))
	                .ignoring(NoSuchElementException.class)
	                .withMessage("===element not found==");
	        
	          return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		}
		
		
		
		
		public void clickWhenReady(By locator, int timeOut) {
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		      wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
		}
		
		public  String waitForTitleContains(String titlefraction, int timeOut) {
			 WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		        try {
		        	wait.until(ExpectedConditions.titleContains(titlefraction));
		        	return driver.getTitle();
		        }
		        catch(TimeoutException e) {
		        	System.out.println("title not found");
		        }
		        return driver.getTitle();
		}
		
		public  String waitForTitleToBe(String titleValue, int timeOut) {
			 WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		        try {
		        	wait.until(ExpectedConditions.titleIs(titleValue));
		        	return driver.getTitle();
		        }
		        catch(TimeoutException e) {
		        	System.out.println("title not found");
		        }
		        return driver.getTitle();
		}
		
		public  String waitForURLContains(String UrlFraction, int timeOut) {
			 WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		        try {
		        	wait.until(ExpectedConditions.urlContains(UrlFraction));
		        	return driver.getCurrentUrl();
		        }
		        catch(TimeoutException e) {
		        	System.out.println("URL not found");
		        }
		        return driver.getCurrentUrl();
		}
		
		public  String waitForURLToBe(String UrlVale, int timeOut) {
			 WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		        try {
		        	wait.until(ExpectedConditions.urlToBe(UrlVale));
		        	return driver.getCurrentUrl();
		        }
		        catch(TimeoutException e) {
		        	System.out.println("URL not found");
		        }
		        return driver.getCurrentUrl();
		}
		
		public  Alert waitForJSAlert(int timeOut) {
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
			return wait.until(ExpectedConditions.alertIsPresent());
		}
		
		
		public  Alert waitForJSAlert(int timeOut,int intervalTime) {
			 Wait<WebDriver> wait=new FluentWait<WebDriver>(driver)
		                .withTimeout(Duration.ofSeconds(timeOut))
		                .pollingEvery(Duration.ofSeconds(intervalTime))
		                .ignoring(NoAlertPresentException.class)
		                .withMessage("===alert not found==");
		        
		          return wait.until(ExpectedConditions.alertIsPresent());
		}
		
		public  String getAlertText(int timeOut) {
			Alert alert= waitForJSAlert(timeOut);
			String text=alert.getText();
			alert.accept();
			return text;
		}
		
		public  void acceptAlert(int timeOut) {
			 waitForJSAlert(timeOut).accept();
		}
		
		public  void dissmisAlert(int timeOut) {
			 waitForJSAlert(timeOut).dismiss();
		}
		
		public  void alerSendKeys(int timeOut, String value) {
			Alert alert= waitForJSAlert(timeOut);
			alert.sendKeys(value);
			alert.accept();
		}
		
		public void waitForFrameByLocator(By framelocator, int timeOut) {
			 WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(framelocator));
		}
		
		public void waitForFrameByLocator(By framelocator, int timeOut,int intervalTime) {
			 Wait<WebDriver> wait=new FluentWait<WebDriver>(driver)
		                .withTimeout(Duration.ofSeconds(timeOut))
		                .pollingEvery(Duration.ofSeconds(intervalTime))
		                .ignoring(NoSuchFrameException.class)
		                .withMessage("===Frame not found==");
		        
		           wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(framelocator));
		}
		
		

		public void waitForFrameByIndex(By frameIndex, int timeOut) {
			 WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameIndex));
		}
		
		public void waitForFrameByIdOrName(By frameIdOrName, int timeOut) {
			 WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameIdOrName));
		}
		
		public void waitForFrameElement(By frameElement, int timeOut) {
			 WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameElement));
		}
}
