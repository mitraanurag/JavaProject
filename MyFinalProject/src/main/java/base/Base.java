package base;

import java.io.FileInputStream;

import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;


public class Base {
	
	protected WebDriver driver;
	public Properties prop;
	
	
	public WebDriver setupBrowser(String browser) throws IOException {
		if(browser.equalsIgnoreCase("chrome")) {
			data();
		     driver= new ChromeDriver();
		     driver.manage().window().maximize();
				driver.get(prop.getProperty("url"));
		}
		
		return driver;
		
	}
 
	public void data() throws IOException {
		prop= new Properties();
		FileInputStream file = new FileInputStream("config.properties");
		 prop.load(file);
		
	}
	
	
	public void tearDown() {
		driver.quit();
	}
}
