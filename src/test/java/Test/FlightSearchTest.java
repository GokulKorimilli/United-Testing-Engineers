package Test;

import org.testng.Assert;
import org.testng.annotations.Test;
import Basic.Basic;
import Pages.HomePage;
import Pages.SearchPage;
import Pages.ResultPage;

public class FlightSearchTest extends Basic {

    @Test
    public void searchFlightsTest() throws Exception {

        HomePage home = new HomePage(driver);
        SearchPage search = new SearchPage(driver);
        ResultPage result = new ResultPage(driver);

        home.closePopup();

        search.enterFromCity("Hyderabad");
        search.enterToCity("Hyderabad");
        search.selectDate();
        search.clickSearch();

        boolean flights = result.isFlightsDisplayed();

        Assert.assertTrue(flights, "Flights not found ❌");

        result.takeScreenshot();

        System.out.println("Flights Found ✅");
    }
}