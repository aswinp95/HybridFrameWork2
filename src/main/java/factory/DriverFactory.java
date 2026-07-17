package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	
	public static WebDriver createDriver(String browserName) {
		WebDriver driver;
		
		switch(browserName.toLowerCase()) {
		
		case "chrome":
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver(new ChromeOptions());
		break;
		
		case "firefox" :
		WebDriverManager.firefoxdriver().setup();
		driver = new FirefoxDriver();
		break;
		
		case "edge":
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			break;
			
			default : 
				throw new IllegalArgumentException("Unsupported browser"+browserName);
		}
		return driver; 
	}

}
