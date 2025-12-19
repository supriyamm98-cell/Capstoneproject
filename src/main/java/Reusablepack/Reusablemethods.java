package Reusablepack;

import org.openqa.selenium.WebElement;

public class Reusablemethods {
	// Check if an element is both visible and enabled
    public static boolean isElementClickable(WebElement element) {
        return element != null && element.isDisplayed() && element.isEnabled();
    }

    // Get the placeholder attribute of an element
    @SuppressWarnings("deprecation")
	public static String getPlaceholder(WebElement element) {
        if (element != null) {
            return element.getAttribute("placeholder");
        }
        return null;
    }
}
