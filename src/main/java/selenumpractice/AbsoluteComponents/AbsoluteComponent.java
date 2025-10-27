package selenumpractice.AbsoluteComponents;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Mounika.Seleniumpractice.pageobjects.CartPage;
import Mounika.Seleniumpractice.pageobjects.OrderPage;
public class AbsoluteComponent {
WebDriver driver;
	public AbsoluteComponent(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		}
	@FindBy(css="[routerlink*=\"cart\"]")
	WebElement cart;
	@FindBy(css="[routerlink*=\"myorders\"]")
	WebElement orderHeader;
	public void waitForElementToAppear(By FindBy) {//this method is for findbylocator to appear
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(FindBy));
		}
	
	//this method is for webelement to appear
	public void waitForWebElementToAppear(WebElement FindBy) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(FindBy));;
		}
	
	
	
	
public CartPage gotToCart() {
	cart.click();
	CartPage cartPage = new CartPage(driver);
	return cartPage;
}

public OrderPage gotToOrder() {
	orderHeader.click();
	OrderPage orderPage = new OrderPage(driver);
	return orderPage;
}



}