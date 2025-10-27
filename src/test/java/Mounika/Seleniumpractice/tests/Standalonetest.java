package Mounika.Seleniumpractice.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Mounika.Seleniumpractice.pageobjects.CataloguePage;
import Mounika.Seleniumpractice.pageobjects.LandingPage;


public class Standalonetest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//String productname = "ZARA COAT 3";
		String productname= "ZARA COAT 3";
		WebDriver driver=new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.rahulshettyacademy.com/client");
		driver.manage().window().maximize();
		LandingPage landingPage = new LandingPage(driver);
		driver.findElement(By.cssSelector("#userEmail")).sendKeys("patilmounikaa@gmail.com");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Sudhakar77$");
		driver.findElement(By.id("login")).click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod = products.stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals(productname)).findFirst().orElse(null);
		
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role=\"alert\"]")));
		driver.findElement(By.cssSelector("[routerlink*=\"cart\"]")).click();
		
		List<WebElement> cartproducts=driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match  = cartproducts.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(productname));
		Assert.assertTrue(match);
		Actions a=new Actions(driver);
		WebElement targetElement = driver.findElement(By.cssSelector(".totalRow button"));
	    a.scrollToElement(targetElement).build().perform();
	    targetElement.click();
		a.sendKeys(driver.findElement(By.xpath("//*[@placeholder=\"Select Country\"]")),"India").build().perform();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.xpath("//button[contains(@class,\"ta-item\")][2]")).click();
		WebElement submit=driver.findElement(By.cssSelector(".action__submit"));
		a.scrollToElement(submit).build().perform();
		submit.click();
		String confirmessage=driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		driver.close();
	}
}
