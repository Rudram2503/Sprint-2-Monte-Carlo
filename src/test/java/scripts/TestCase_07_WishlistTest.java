package scripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import genericLib.BaseClass;
import pom.AddToCart;
import pom.LoginPage;
import org.openqa.selenium.By;

public class TestCase_07_WishlistTest extends BaseClass {

    @Test
    public void addToWishlistTest() throws Exception {
        // Step 1: Login first
        LoginPage lp = new LoginPage(driver);
        lp.clickLogin();
        lp.performLogin(readProperty.getData("email"), readProperty.getData("password"));
        
        // Verify login was successful
        String accountUrl = "https://www.montecarlo.in/account";
        Assert.assertEquals(driver.getCurrentUrl(), accountUrl, "Login failed. Cannot proceed with Wishlist test.");

        // Step 2: Go to MEN category
        AddToCart ac = new AddToCart(driver);
        ac.clickMenCategory();
        Thread.sleep(2000);

        // Step 3: Click on wishlist icon for a product
        driver.findElement(By.xpath("//*[@id=\"facet-main\"]/product-list/div/product-item[1]/div[1]")).click();
        Thread.sleep(2000);

        // Step 4: Navigate to wishlist
        driver.findElement(By.xpath("//*[@id=\"shopify-section-sections--24442057392416__header\"]/div/div/div/div/div/ul/li[1]/a/span[2]")).click();
        Thread.sleep(2000);


    }
}
