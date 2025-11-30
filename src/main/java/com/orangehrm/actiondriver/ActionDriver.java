package com.orangehrm.actiondriver;

import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.orangehrm.base.BaseClass;

public class ActionDriver {

	
	private WebDriver driver;
	private WebDriverWait wait;
	public static final Logger logger=BaseClass.logger;
	
	
	public ActionDriver(WebDriver driver) throws NumberFormatException {
		this.driver=driver;
		int explicitWait=Integer.parseInt(BaseClass.getProp().getProperty("explicitWait"));
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(explicitWait));
		logger.info("WebDriver instance is created");
	}
	
	
	//Method to click an Element
	public void click(By by) {
		String elementDescription=getElementDescription(by);
		try {
			waitForElementToBeClickable(by);
			driver.findElement(by).click();
			logger.info("Clicked an Element---->"+elementDescription);
		} catch (Exception e) {
			System.out.println("Unable to click element : "+e.getMessage());
		}
	}
	
	
	//Method to enter text into an input field
	public void enterText(By by,String value) {
		try {
			waitForElementToBeVisible(by);
			driver.findElement(by).clear();
			driver.findElement(by).sendKeys(value);
		} catch (Exception e) {
			System.out.println("Unable to enter the value :"+e.getMessage());
		}
	}
	
	//Method to get text from an input field
	public String getText(By by) {
		try {
			waitForElementToBeVisible(by);
			return driver.findElement(by).getText();
		} catch (Exception e) {
			System.out.println("Unable to get Text");
			return "";
		}
	    	
	}
	
	
	//Method to compare Two Text -- Chnage return value either to boolean or string
	public boolean compareText(By by,String expectedText) {
		try {
			waitForElementToBeVisible(by);
			String actualText=driver.findElement(by).getText();
			if(expectedText.equals(actualText)) {
				System.out.println("Text are matching : "+actualText+"equals"+expectedText);
				return true;
			}
			else {
				System.out.println("Text are not matching : "+actualText+"not equals"+expectedText);
				return false;
			}
				} catch (Exception e) {
					System.out.println("Unable to compare texts  : "+e.getMessage());
		}
		return false;
		
	}
	
	//Method to check if element isDisplayed
	
	public boolean isDisplayed(By by) {
		try {
			waitForElementToBeVisible(by);
			boolean isDisplayed=driver.findElement(by).isDisplayed();
			if(isDisplayed) {
				System.out.println("Element is Displayed");
				return isDisplayed;
			}
			else {
				return isDisplayed;
			}
		} catch (Exception e) {
			System.out.println("Element is not displayed"+e.getMessage());
			return false;
		}
	}
	
	
	//Wait for page Load
	public void waitForPageLoad(int timeOutInSec) {
		try {
			wait.withTimeout(Duration.ofSeconds(timeOutInSec)).until(WebDriver -> ((JavascriptExecutor) WebDriver)
					.executeScript("return document.readyState").equals("complete"));
			System.out.println("Page loaded successfully.");
		} catch (Exception e) {
			System.out.println("Page did not load within " + timeOutInSec + " seconds. Exception: " + e.getMessage());
		}
	}
	//Scroll to an Element
	public void scrollToElement(By by) {
		try {
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement element = driver.findElement(by);
			js.executeScript("arguments[0].scrollIntoView(true);", element);
		} catch (Exception e) {
			
			System.out.println("Unable to locate element:" + e.getMessage());
		}
	}
	
	//Wait for elements to be Click able
	private void waitForElementToBeClickable(By by) {
		
		try {
			wait.until(ExpectedConditions.elementToBeClickable(by));
		}catch(Exception e) {
			System.out.println("Element is not clickable :"+e.getMessage());
		}
	}
	
	// Wait for element to be visible
	private void waitForElementToBeVisible(By by) {
	    try {
	        wait.until(ExpectedConditions.visibilityOfElementLocated(by));
	    } catch (Exception e) {
	        System.out.println("Element is not visible: " + e.getMessage());
	    }
	}
	
	// Method to get the description of an element using By locator
		public String getElementDescription(By locator) {
			// Check for null driver or locator to avoid NullPointerException
			if (driver == null) {
				return "Driver is not initialized.";
			}
			if (locator == null) {
				return "Locator is null.";
			}

			try {
				// Find the element using the locator
				WebElement element = driver.findElement(locator);

				// Get element attributes
				String name = element.getDomProperty("name");
				String id = element.getDomProperty("id");
				String text = element.getText();
				String className = element.getDomProperty("class");
				String placeholder = element.getDomProperty("placeholder");

				// Return a description based on available attributes
				if (isNotEmpty(name)) {
					return "Element with name: " + name;
				} else if (isNotEmpty(id)) {
					return "Element with ID: " + id;
				} else if (isNotEmpty(text)) {
					return "Element with text: " + truncate(text, 50);
				} else if (isNotEmpty(className)) {
					return "Element with class: " + className;
				} else if (isNotEmpty(placeholder)) {
					return "Element with placeholder: " + placeholder;
				} else {
					return "Element located using: " + locator.toString();
				}
			} catch (Exception e) {
				// Log exception for debugging
				e.printStackTrace(); // Replace with a logger in a real-world scenario
				return "Unable to describe element due to error: " + e.getMessage();
			}
		}
		
		// Utility method to check if a string is not null or empty
		private boolean isNotEmpty(String value) {
			return value != null && !value.isEmpty();
		}
	
		
		// Utility method to truncate long strings
		private String truncate(String value, int maxLength) {
			if (value == null || value.length() <= maxLength) {
				return value;
			}
			return value.substring(0, maxLength) + "...";
		}
}