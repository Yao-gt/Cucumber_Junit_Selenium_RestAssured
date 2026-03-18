package common;

import java.time.Duration;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class SeleniumUtils {

	WebDriver driver;
	WebDriverWait wait;
	public SeleniumUtils(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10, 1));
	}
	
	//Actions
	public void click(String xpath) {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
		driver.findElement(By.xpath(xpath)).click();		
	}
	
	public void setText(String xpath, String text) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
		driver.findElement(By.xpath(xpath)).sendKeys(text);
	}
	
	public void mouseOver(String xpath) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
		Actions a = new Actions(driver);
		a.moveToElement(driver.findElement(By.xpath(xpath))).perform();
	}
	
	public List<WebElement> getElements(String xpath){
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(xpath)));
		return driver.findElements(By.xpath(xpath)) ;
	}
	

	//Assert
	public void assertXpath(String xpath, String type) {
		//type = Login, Register, Schedule
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
		boolean x = driver.findElement(By.xpath(xpath)).isDisplayed();
		Assert.assertTrue(x);
		if(x) {
			System.out.println(type + " Successful");
		}
	}
	
}
