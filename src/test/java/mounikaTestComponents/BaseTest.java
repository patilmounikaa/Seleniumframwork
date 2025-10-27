package mounikaTestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Mounika.Seleniumpractice.pageobjects.LandingPage;

public class BaseTest {

	public WebDriver driver;//declared driver globally
	public LandingPage landingpage;
	public WebDriver initializeDriver() throws IOException{
	
		
		Properties prop=new Properties();//object creation for properties class in java
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\seleniumpractice\\resources\\GlobalData.properties");
		prop.load(fis);
		String browsername=System.getProperty("browser")!=null? System.getProperty("browser"):prop.getProperty("browser");
		if(browsername.equalsIgnoreCase("Chrome"))
		{ 
			driver=new ChromeDriver();
		}
		else if(browsername.equalsIgnoreCase("Firefox"))
		{
			 driver=new FirefoxDriver();//as driver is declared globally,u can directly use it without intializatioe here	
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.get("https://www.rahulshettyacademy.com/client");
		driver.manage().window().maximize();
		return driver;
		}
	@BeforeMethod
	public LandingPage launchApplication() throws IOException {
		
	driver=initializeDriver();
	landingpage = new LandingPage(driver);//declared it on the top aso that it is accessible
	landingpage.Goto();
	return landingpage;
}
	@AfterMethod
	public void tearDown() {
	driver.close();
	}
	public List<HashMap<String, String>> getJsonDataToMap(String filePath ) throws IOException {

		//read json to string
		String jsonContent = FileUtils.readFileToString(new File(filePath),StandardCharsets.UTF_8);

		//convert string to hashmap using java insatll jacksondatabind
		ObjectMapper mapper=new ObjectMapper();
		List<HashMap<String,String>> data=mapper.readValue(jsonContent,new TypeReference<List<HashMap<String,String>>>(){});
		return data;
	}
	public String getScreenshot(String testCaseName,WebDriver driver)throws IOException
	{
	TakesScreenshot ts=(TakesScreenshot)driver;
	File source=ts.getScreenshotAs(OutputType.FILE);
	File file=new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
	FileUtils.copyFile(source,file);
	return System.getProperty("user.dir")+"//reports//"+testCaseName+".png";//returninig the path of the screenshot
}
	}
