package Mounika.Seleniumpractice.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import selenumpractice.AbsoluteComponents.AbsoluteComponent;

public class LandingPage extends AbsoluteComponent {
WebDriver driver;
public LandingPage(WebDriver driver){
super(driver);
this.driver=driver;
PageFactory.initElements(driver,this);

}
	//WebElement userEmail=driver.findElement(By.cssSelector("#userEmail"));
@FindBy(css="#userEmail")
WebElement userEmail;

@FindBy(xpath="//input[@type='password']")
WebElement passwordEle;
@FindBy(css="[class*='ng-star']")
WebElement errorMessage;

@FindBy(id="login")
WebElement submit;
public CataloguePage loginApplication(String email,String password) {
	userEmail.sendKeys(email);
	passwordEle.sendKeys(password);
	submit.click();
	CataloguePage cataologuePage=new CataloguePage(driver);
	return cataologuePage;
}
public void Goto() {

	driver.get("https://www.rahulshettyacademy.com/client");
}

public String geterrormessage() {
	waitForWebElementToAppear(errorMessage);
	return errorMessage.getText();

}

}
