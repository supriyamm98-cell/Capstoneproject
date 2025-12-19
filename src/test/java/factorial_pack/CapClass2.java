package factorial_pack;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.testng.Assert;
	import org.testng.annotations.Test;

import Reusablepack.Baseclass;
import Reusablepack.Reusablemethods;

	
	public class CapClass2  extends Baseclass{
		 @Test
		    public void verifyPageDetails() {
		        WebElement textbox = driver.findElement(By.id("number"));
		        String placeholder = Reusablemethods.getPlaceholder(textbox);
		        Assert.assertEquals(placeholder, "Enter an integer", " Placeholder mismatch");

		        String title = driver.getTitle();
		        Assert.assertTrue(title.contains("Factorial"), " Title mismatch");

		        String url = driver.getCurrentUrl();
		        Assert.assertTrue(url.contains("https"), " URL mismatch");
		    }
		

	}


