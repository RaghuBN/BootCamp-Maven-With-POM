package com.CoforgeTestAutomation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class MavenTestWithPOM {

	WebDriver driver;
	String ChromeBaseUrl = "https://www.selenium.dev/downloads/";
	String FirefoxBaseUrl = "https://www.hollandandbarrett.com/";
	String EdgeBaseUrl = "https://testng.org/";

	@Test(priority = 2)
	public void ChromeTest() {
		System.setProperty("webdriver.chrome.driver", "./Chrome Browser Jars/chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(ChromeBaseUrl);
		
		String expectedTitle = "Downloads | Selenium";
		String actualTitle = driver.getTitle();		
		String url = driver.getCurrentUrl();
        int urlLength = url.length();
        System.out.println("Current URL: " + url);
        System.out.println("URL Length: " + urlLength);
        
		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test Script Passed: Did a Wonderful Job.....!");
		} else {
			System.out.println("Title not matched: Test Script Failed: Mentor Is Bad ");
		}
		
		String actualURL = url;
		String expectedURL = driver.getCurrentUrl();	
		driver.navigate().refresh();
		if (actualURL.equals(expectedURL)) {
			System.out.println("URL matched: Test Script Passed: Did a Wonderful Job.....! ");
		} else {
			System.out.println("URL not matched: Test Script Failed: Did Job");
		}
		driver.quit();
	}
	
	@Test(priority = 1)
	public void FirefoxTest() {
		System.setProperty("webdriver.gecko.driver", "./Firefox Driver Jars/geckodriver.exe");
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get(FirefoxBaseUrl);

		String expectedTitle = "Holland & Barrett - The UK's Leading Health & Wellness Store";
		String actualTitle = driver.getTitle();
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test Script Passed");
		} else {
			System.out.println("Title not matched: Test Script Failed");
		}
		driver.quit();
	}
	
	@Test(priority = 0)
	public void EdgeTest() {
		System.setProperty("webdriver.edge.driver", "./Edge Driver Jars/msedgedriver.exe");
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get(EdgeBaseUrl);
		
		String expectedTitle = "TestNG Documentation";
		String actualTitle = driver.getTitle();
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test Script Passed");
		} else {
			System.out.println("Title not matched: Test Script Failed");
		}
		driver.quit();
	}
	
	
	
	
}
