package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import factory.DriverFactory;
import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;

public class BaseTest {

	// Each thread has its own WebDriver instance - safe for parallel execution
	private static ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

	// Every test/page objects call this method to get current thread's driver
	public static WebDriver getDriver() {
		return driverThreadLocal.get();
	}
	
	@BeforeMethod
	public void setup() {
		System.out.println(">>> BaseTest.setup() is running <<<");
		String browser = ConfigReader.get("browser");
		WebDriver driver = DriverFactory.createDriver(browser);
		driverThreadLocal.set(driver);
		getDriver().manage().window().maximize();
		getDriver().get(ConfigReader.get("baseUrl"));
	}
	
	@AfterMethod
	public void tearDown() {
		if(getDriver()!=null) {
			getDriver().quit();
			driverThreadLocal.remove(); //prevents memory leaks between test runs
		}
	}

}
