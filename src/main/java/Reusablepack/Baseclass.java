package Reusablepack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Baseclass {

	public static WebDriver driver;

	@BeforeMethod
	public void appLaunch() {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\supri\\OneDrive\\Desktop\\Jarfiles\\chromedriver.exe");

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://qainterview.pythonanywhere.com/");
	}

	@AfterMethod
	public void appClose() {
		if (driver != null) {
			driver.quit();
		}
	}

}
