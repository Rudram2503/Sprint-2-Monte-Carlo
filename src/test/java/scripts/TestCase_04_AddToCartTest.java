package scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import genericLib.BaseClass;
import pom.AddToCart;

public class TestCase_04_AddToCartTest extends BaseClass {

    @Test
    public void addProductToCartTest() throws InterruptedException {
        AddToCart ac = new AddToCart(driver);
        ac.clickMenCategory();
        Thread.sleep(2000);

        ac.selectProduct1(driver);
        Thread.sleep(1000);

        ac.goToCart();

        WebElement qtyInput = driver.findElement(By.xpath("//input[@class='quantity-selector__input text--xsmall' and @name='updates[]']"));
        String quantity = qtyInput.getAttribute("value");
        Assert.assertEquals(quantity, "1", "Cart quantity is not 1 as expected.");
    }
}
