package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	private static Properties prop;
	
	static {
	try {
		FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
		prop = new Properties();
		prop.load(fis);
	} catch (IOException e) {
		throw new RuntimeException("config.properties not found or unreadable");
	}
	
	}
	
	public static String get(String key) {
		String value = prop.getProperty(key);
		if(value==null) {
			throw new RuntimeException("Key not found in config.properties: " + key);
		}
		return value;
	}
}
