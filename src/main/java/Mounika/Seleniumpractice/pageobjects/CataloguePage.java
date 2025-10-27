package Mounika.Seleniumpractice.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import selenumpractice.AbsoluteComponents.AbsoluteComponent;

public class CataloguePage extends AbsoluteComponent {
WebDriver driver;
public CataloguePage(WebDriver driver){
	super(driver);	
this.driver=driver;
PageFactory.initElements(driver,this);
}

@FindBy(css=".mb-3")
List<WebElement> products;
By productsBy =By.cssSelector(".mb-3");
By addtocart=By.cssSelector(".card-body button:last-of-type");
By toastmessage=By.xpath("//div[@role=\"alert\"]");
public List<WebElement> getProductList()
{
	waitForElementToAppear(productsBy);
return products;
}

public WebElement getProductNameByName(String productname) {
	WebElement prod = getProductList().stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals(productname)).findFirst().orElse(null);
return prod;
}
public void Addproducttocart(String productname) {
	WebElement prod=getProductNameByName(productname);
	prod.findElement(addtocart).click();
	waitForElementToAppear(toastmessage);
}
}