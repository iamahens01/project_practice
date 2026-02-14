package base;


	import java.util.Properties;
	import java.io.*;

import org.openqa.selenium.WebDriver;

	public class Base {
		public static WebDriver driver;
		
		
		public String getUrl() throws Exception {
			Properties prop= new Properties();
			prop.load(new FileInputStream("C:\\Users\\Sneha.Saxena\\eclipse-workspace\\project_practice\\src\\main\\java\\data.properties"));
			return prop.getProperty("url");
		}

	}


