package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;
import java.io.File;
import java.nio.file.Files;

public class ResultPage {

    WebDriver driver;
    WebDriverWait wait;

    public ResultPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isFlightsDisplayed() {

        try {
            List<WebElement> flights = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                    By.xpath("//div[@data-testid='airlineBlock']")));

            System.out.println("Flights count: " + flights.size());

            return flights.size() > 0;

        } catch (Exception e) {
            System.out.println("Flights not found");
            return false;
        }
    }

    public void takeScreenshot() throws Exception {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File("./cleartrip_result.png");
        Files.copy(src.toPath(), dest.toPath());
    }
}