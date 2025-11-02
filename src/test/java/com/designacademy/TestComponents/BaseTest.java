package com.designacademy.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.designacademy.pageobjects.landingPage;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	public WebDriver driver;
	public landingPage landingPage;
	
	// Maintain one global place to maintain driver and browser setup 
	
	public WebDriver initalizeDriver() throws IOException{
		
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "//src//main//java//rahulshettyacademy//resources//GlobalData.properties");
      
		prop.load(fis);
		  
		String browserName = System.getProperty("browser")!=null? System.getProperty("browser"): 
					prop.getProperty("browser");
        if (browserName.contains("chrome"))
        {
        	ChromeOptions options = new ChromeOptions();
    		WebDriverManager.chromedriver().setup();
    		if(browserName.contains("headless"))
    		{
    		options.addArguments("headless");// headless mode
    		}
    		 driver = new ChromeDriver(options);
    		 driver.manage().window().setSize(new Dimension(1440,900));// Maximize screen 
    		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); it will not take much effec when run in headless mode so use dimentions 
    		//driver.manage().window().maximize();
        	
        }
        
        else if (browserName.equals("firefox")){
        	// FireFox
        	
        }
        
        else {
        	
        System.setProperty("webdriver.edge.driver","edge.exe");
        {
        	 driver = new EdgeDriver();
        }
        	//
        }
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		return driver;
	
	}
	
	
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException
	{
		//read json to string
		String jsonContent = 	FileUtils.readFileToString(new File(filePath), 
			StandardCharsets.UTF_8);
	
	//String to HashMap- Jackson Databind
	
	 ObjectMapper mapper = new ObjectMapper();
	  List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
      });
	  return data;
	
	//{map, map}

	}
	
	//getscreenshot method
	public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
		
		
	}
	
	
	// Make it run for the groups
	@BeforeMethod(alwaysRun=true)
	public landingPage launchApplication() throws IOException
	{
		driver = initalizeDriver();
		landingPage = new landingPage(driver);
		landingPage.goTo();
		return landingPage;	
	}
	
	@AfterMethod(alwaysRun=true)
	public  void tearDown()
	{
		driver.close();
	}
	
	

}
