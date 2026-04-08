package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	 WebDriver driver;
	    WebDriverWait wait;

	    public HomePage(WebDriver driver) {
	        this.driver = driver;
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	    public void closePopup() {
	        try {
	            wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//button[contains(text(),'Later')]"))).click();
	        } catch (Exception e) {
	            System.out.println("No popup");
	        }
	    }
	    
	    public void handleLoginPopup() {

	        try {
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	            WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(
	                    By.xpath("//div[@role='dialog']//button")));

	            closeBtn.click();

	            System.out.println("Popup closed");

	        } catch (Exception e) {
	            System.out.println("No popup");
	        }
	    }
}
