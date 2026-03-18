package stepDefinitions;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import common.SeleniumUtils;
import common.Utilities;

public class ParentStepDefinition {

	static WebDriver driver;
	Utilities util;
	SeleniumUtils seleniumUtils;
	
	public void setup() throws IOException {
		System.out.println("Start Setup");
		util = new Utilities();
		System.setProperty("webdriver.chrome.driver", util.getGlobalValue("chromePath"));
		driver = new ChromeDriver();
		driver.get(util.getGlobalValue("applicationUrl"));
		seleniumUtils = new SeleniumUtils(driver);
		driver.manage().window().maximize();
	}
	
	
	
}
