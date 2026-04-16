package utils;

import java.util.Properties;

public class ConfigReader {
	
	private static Properties prop;
	
	static {
		try {
			prop = new Properties();
			// Load config.properties from classpath
			ClassLoader loader = Thread.currentThread().getContextClassLoader();
			try (java.io.InputStream is = loader.getResourceAsStream("config.properties")) {
				if (is == null) {
					throw new RuntimeException("config.properties not found in classpath");
				}
				prop.load(is);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static String get(String key)
	{
		return prop.getProperty(key);
	}
}