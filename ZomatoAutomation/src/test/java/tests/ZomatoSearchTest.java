package tests;

import org.testng.annotations.Test;
import pages.HomePage;
import utils.BaseTest;

public class ZomatoSearchTest extends BaseTest {

    @Test
    public void testSearchRestaurants() {
        driver.get("https://www.zomato.com/");
        HomePage homePage = new HomePage(driver);
        homePage.searchRestaurant("Pizza");
    }
}
