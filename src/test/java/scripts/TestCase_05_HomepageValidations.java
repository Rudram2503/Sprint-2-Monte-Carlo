package scripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import genericLib.BaseClass;
import pom.HomePage;

public class TestCase_05_HomepageValidations extends BaseClass {

    @Test(priority = 1)
    public void verifyHomepageTitleTest() {
        String expectedTitle = "Online Shopping Brand For Men, Women & Kids - Monte Carlo";
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, expectedTitle, "Homepage title does not match.");
    }

    @Test(priority = 2)
    public void scrollToFooterAndVerifyNewsletterTest() throws Exception {
        HomePage hp = new HomePage(driver);
        hp.scrollToNewslettermail();
    }
}
