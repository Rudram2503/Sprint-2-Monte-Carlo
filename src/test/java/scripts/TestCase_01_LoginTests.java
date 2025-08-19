package scripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import genericLib.BaseClass;
import pom.LoginPage;

public class TestCase_01_LoginTests extends BaseClass {

    @Test(priority = 1)
    public void validLoginTest() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.clickLogin();
        lp.performLogin(readProperty.getData("email"), readProperty.getData("password"));

        // Assertion: Verify URL changes to account page
        String expectedUrl = "https://www.montecarlo.in/account";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl, "Login was not successful.");
    }

    @Test(priority = 2)
    public void invalidLoginTest() throws Exception {
        LoginPage lp = new LoginPage(driver);
        lp.clickLogin();
        lp.performLogin(readProperty.getData("invalidEmail"), readProperty.getData("invalidPassword"));

        // Assertion: Verify error message
        Assert.assertTrue(lp.getErrorMessage().isDisplayed(), "Error message for invalid login is not visible.");
    }
}
