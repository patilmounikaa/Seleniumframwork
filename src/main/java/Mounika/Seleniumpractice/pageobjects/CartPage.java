package Mounika.Seleniumpractice.pageobjects;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import selenumpractice.AbsoluteComponents.AbsoluteComponent;

public class CartPage extends AbsoluteComponent{
WebDriver driver;

@FindBy(css=".totalRow button")
WebElement targetElement;

@FindBy(css = ".cartSection h3")
private List<WebElement> productTitles;

public CartPage(WebDriver driver) {
	super(driver);
	this.driver=driver;
	PageFactory.initElements(driver,this);
}

public Boolean VerifyProductDisplay(String productname) {

	Boolean match  = productTitles.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(productname));
return match;

}
public  CheckoutPage goToCheckout(){
	Actions a = new Actions(driver);
	a.scrollToElement(targetElement).build().perform();
	targetElement.click();
return new CheckoutPage(driver);
}

}

