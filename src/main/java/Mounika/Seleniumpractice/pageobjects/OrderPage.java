package Mounika.Seleniumpractice.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import selenumpractice.AbsoluteComponents.AbsoluteComponent;

public class OrderPage extends AbsoluteComponent {
	WebDriver driver;
	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver=driver;// TODO Auto-generated constructor stub
		PageFactory.initElements(driver,this);
	}

	@FindBy(css = "tr td:nth-child(3)")
	private List<WebElement> productNames;

	public Boolean OrderDisplay(String productname) {

		Boolean match  = productNames.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(productname));
	return match;

}
	}
