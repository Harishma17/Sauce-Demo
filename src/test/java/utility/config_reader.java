package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class config_reader {
	private static Properties prop;
	
	public static void loadconfig()
	{
		try
		{
			FileInputStream file = new FileInputStream("src/main/resources/config/configuration.properties");
			prop = new Properties();
			prop.load(file);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}
	
	public static String getProperty(String key)
	{
		if(prop == null)
		{
			loadconfig();
		}
		return prop.getProperty(key);
	}
}
