package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class SearchPage {

    WebDriver driver;
    WebDriverWait wait;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterFromCity(String city) {
        WebElement from = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//input[@placeholder='Where from?']")));

        from.click();
        from.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        from.sendKeys(city);

        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//p[contains(text(),'" + city + "')]"))).click();
    }

    public void enterToCity(String city) {
        WebElement to = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//input[@placeholder='Where to?']")));

        to.click();
        to.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        to.sendKeys(city);

        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//p[contains(text(),'" + city + "')]"))).click();
    }

    public void selectDate() {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@data-testid='dateSelectOnward']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("(//div[contains(@class,'DayPicker-Day') and not(contains(@class,'disabled'))])[2]")))
            .click();
    }

    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//h4[text()='Search flights']/ancestor::button"))).click();
    }
}