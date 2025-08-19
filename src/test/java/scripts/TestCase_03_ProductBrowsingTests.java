package scripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import genericLib.BaseClass;
import pom.HomePage;

public class TestCase_03_ProductBrowsingTests extends BaseClass {

    @Test(priority = 1)
    public void searchProductTest() throws Exception {
        HomePage hp = new HomePage(driver);
        hp.openSearchBtn();
        hp.searchForProduct(readProperty.getData("productName"));
        hp.submitSearch();

        String searchUrl = driver.getCurrentUrl();
        Assert.assertTrue(searchUrl.contains("q=" + readProperty.getData("productName")), "Search results page did not load.");
    }

    @Test(priority = 2)
    public void navigateToFormalShirtsTest() {
        HomePage hp = new HomePage(driver);
        hp.hoverMen(driver, utilities);
        hp.openFormalShirts();

        String expectedTitle = "Men Formal Dress | Buy Best Formal Shirt For Men Online - Monte Carlo";
        Assert.assertTrue(driver.getTitle().contains(expectedTitle), "Not on the Formal Shirts page.");
    }
}
