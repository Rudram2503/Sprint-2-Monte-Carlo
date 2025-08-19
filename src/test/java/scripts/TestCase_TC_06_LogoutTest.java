package scripts;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import genericLib.BaseClass;
import pom.LoginPage;

public class TestCase_TC_06_LogoutTest extends BaseClass {

    @Test
    public void logoutTest() throws Exception {
        // Login
        LoginPage lp = new LoginPage(driver);
        lp.clickLogin();
        lp.performLogin(readProperty.getData("email"), readProperty.getData("password"));

        // Verify login
        String accountUrl = "https://www.montecarlo.in/account";
        Assert.assertEquals(driver.getCurrentUrl(), accountUrl, "Login failed.");

        // Logout
        driver.findElement(By.xpath("//a[text()='Logout']")).click();

    }
}
