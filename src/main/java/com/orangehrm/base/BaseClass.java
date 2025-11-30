package com.orangehrm.base;

import java.io.FileInputStream;

import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.utilities.LoggerManager;



public class BaseClass {
	
	protected static Properties prop;
	protected static WebDriver driver;
	private static ActionDriver actionDriver;
	public static final Logger logger=LoggerManager.getLogger(BaseClass.class);

	@BeforeSuite
	public void loadConfig() throws IOException {
		// Load the configuration file
		prop = new Properties();
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "/src/main/resources/config.properties");
		prop.load(fis);
		logger.info("Config.properties file loaded");
	
	}
	
	public void launchBrowser() {
		String browser=prop.getProperty("browser");
		if(browser.equalsIgnoreCase("chrome")) {
			
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
	
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
	}
	
	
	@BeforeMethod
	public  void setup() throws IOException {
		System.out.println("Setting up WebDriver for:" + this.getClass().getSimpleName());
		launchBrowser();
		configureBrowser();
		staticWait(10);
		
		logger.info("Webdriver initialized and webdriver maximized");
		logger.trace("This is a trace message");
		logger.error("This is a error message");
		logger.debug("This is a debug message");
		logger.fatal("This is a fatal message");
		logger.warn("This is a warning message");
		//Initialize Action Driver only once
		if(actionDriver==null) {
			System.out.println("Action Driver instance is created");
			actionDriver=new ActionDriver(getDriver());
			logger.info("Action Driver instance is created"+Thread.currentThread().getId());
			
		}
	}
	
	private void configureBrowser() {
		// Implicit Wait
		int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

		// maximize the browser
		driver.manage().window().maximize();

		
		driver.get(prop.getProperty("url_base"));
		// Navigate to URL
		/*try {
			getDriver().get(prop.getProperty("url"));
		} catch (Exception e) {
			System.out.println("Failed to Navigate to the URL:" + e.getMessage());
		} */
		
//		if (seleniumGrid) {
//			getDriver().get(prop.getProperty("url_grid"));
//		} else {
//			getDriver().get(prop.getProperty("url_local"));
//		}
	}

	@AfterMethod
	public  void tearDown() {
		if (driver != null) {
			try {
				driver.quit();
			} catch (Exception e) {
				System.out.println("unable to quit the driver:" + e.getMessage());
			}
		}
		System.out.println("WebDriver instance is closed");
		driver=null;
		actionDriver=null;
	}
	
	//Prop getter Method
	public static Properties getProp() {
		return prop;
	}
	
	//Driver getter Method
//	public WebDriver getDriver() {
//		return driver;
//	}
	
	//Driver setter Method
	public void setDriver(WebDriver driver) {
		this.driver=driver;
	}
	
	//Getter method for singleton
	public static WebDriver getDriver() {
		if(driver==null) {
			System.out.println("WebDriver is not initialized");
			throw new IllegalStateException("WebDriver is not initialized");
		}
		return driver;
	}
	
	
	//Getter method for actionDriver singleton
		public static ActionDriver getactionDriver() {
			if(actionDriver==null) {
				System.out.println("actionDriver is not initialized");
				throw new IllegalStateException("ActionDriver is not initialized");
			}
			return actionDriver;
		}
		
	//Static wait for pause
	public void staticWait(int seconds) {
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
	}
}