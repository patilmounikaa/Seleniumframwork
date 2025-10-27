package Mounika.Seleniumpractice.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import selenumpractice.AbsoluteComponents.AbsoluteComponent;

public class CheckoutPage extends AbsoluteComponent {
WebDriver driver;



public CheckoutPage(WebDriver driver){
super(driver);

this.driver=driver;
PageFactory.initElements(driver,this);

}

@FindBy(xpath="//*[@placeholder=\"Select Country\"]")
WebElement country;

@FindBy(css=".action__submit")
WebElement submit;
@FindBy(xpath="//button[contains(@class,\"ta-item\")][2]")
WebElement selectCountry;
By  results=By.cssSelector(".ta-results");
@FindBy(css=".action__submit")
WebElement submitorder;


public void SelectCountry(String countryname) {
	Actions a=new Actions(driver);
	a.sendKeys(country,countryname).build().perform();
	waitForElementToAppear(By.cssSelector(".ta-results"));//since it is by.and not driver .we cannot use findeleement
	selectCountry.click();
}
public ConfirmationPage Submitorder() {
	Actions a = new Actions(driver);
	a.scrollToElement(submitorder).build().perform();
		submitorder.click();
		return new ConfirmationPage(driver);
		
		
		
}
	

}
