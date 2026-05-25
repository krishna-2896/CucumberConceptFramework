package com.common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class reusemethod {
	
	WebDriver driver;
	
	public WebDriver BrowserLaunch() {
		driver =new ChromeDriver();
        return driver;
	}

}
