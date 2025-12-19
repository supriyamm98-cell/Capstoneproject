package factorial_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Reusablepack.Baseclass;
import Reusablepack.Reusablemethods;   // ✅ import your utility class

public class CapClass1 extends Baseclass {

    @Test
    public void validateUIElements() {
        WebElement textbox = driver.findElement(By.id("number"));
        WebElement calcBtn = driver.findElement(By.id("getFactorial"));
        WebElement about = driver.findElement(By.xpath("//a[text()='About']"));
        WebElement terms = driver.findElement(By.xpath("//a[text()='Terms and Conditions']"));
        WebElement privacy = driver.findElement(By.xpath("//a[text()='Privacy']"));

        Assert.assertTrue(Reusablemethods.isElementClickable(textbox), "Textbox not clickable");
        Assert.assertTrue(Reusablemethods.isElementClickable(calcBtn), "Calculate button not clickable");
        Assert.assertTrue(Reusablemethods.isElementClickable(about), "About button not clickable");
        Assert.assertTrue(Reusablemethods.isElementClickable(terms), "Terms button not clickable");
        Assert.assertTrue(Reusablemethods.isElementClickable(privacy), "Privacy button not clickable");
    }
}
