package Mounika.Seleniumpractice.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Mounika.Seleniumpractice.pageobjects.CartPage;
import Mounika.Seleniumpractice.pageobjects.CataloguePage;
import Mounika.Seleniumpractice.pageobjects.CheckoutPage;
import Mounika.Seleniumpractice.pageobjects.ConfirmationPage;
import Mounika.Seleniumpractice.pageobjects.LandingPage;
import Mounika.Seleniumpractice.pageobjects.OrderPage;
import mounikaTestComponents.BaseTest;
public class SubmitOrderTest extends BaseTest {
	//public static void main(String[] args) throws InterruptedException {//converted publicstatic to testng test
	//String patilmounikaa@gmail.com= "ZARA COAT 3";
	@Test(dataProvider = "getData",groups={"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException
	{
		//catching data from getdata into these variable above
		//WebDriver driver=new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.get("https://www.rahulshettyacademy.com/client");
		//driver.manage().window().maximize();
		//LandingPage landingPage = new LandingPage(driver);
		LandingPage landingpage=launchApplication();	
//landingPage.Goto();
CataloguePage cataologuePage=landingpage.loginApplication(input.get("email"),input.get("password")); 
				//CataloguePage cataologuePage=new CataloguePage(driver);we can have the object created in the respective page(Ex:once user clicks on login button,we know user will be taken to catalogue page,hence give cataologue page object created in loginmethod in landingpage
				List<WebElement>products=cataologuePage.getProductList();
				cataologuePage.Addproducttocart(input.get("product"));
				CartPage cartPage=cataologuePage.gotToCart();
		        //CartPage cartPage = new CartPage(driver);
Boolean match=cartPage.VerifyProductDisplay(input.get("product"));
Assert.assertTrue(match);
CheckoutPage checkoutPage =cartPage.goToCheckout();

checkoutPage.SelectCountry("India");
ConfirmationPage  confirmationPage=checkoutPage.Submitorder();
String confirmessage=confirmationPage.Verifyconfirmmessage();
Assert.assertTrue(confirmessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));


}
	
//	@Test(dependsOnMethods= {"submitOrder"})
//	public void OrderHistoryTest() throws IOException
//	{
//		CataloguePage cataologuePage=landingpage.loginApplication("patilmounikaa@gmail.com","Sudhakar77$"); 
//		OrderPage orderPage=cataologuePage.gotToOrder();
//			Assert.assertTrue(orderPage.OrderDisplay(productname));
//}
@DataProvider
	//public Object[][] getData() {
	//return new Object[][] {{"patilmounikaa@gmail.com","Sudhakar77$","ZARA COAT 3"},{"patilmounika.biotech@gmail.com","Sudhakar77$","ADIDAS ORIGINAL"}};	
	//}
public Object[][] getData() throws IOException{

/*HashMap<String,String> map=new HashMap<String,String>();
map.put("email","patilmounikaa@gmail.com");
map.put("password","Sudhakar77$");
map.put("product", "ZARA COAT 3");
HashMap<String,String> map1=new HashMap<String,String>();
map1.put("email","patilmounika.biotech@gmail.com");
map1.put("password","Sudhakar77$");
map1.put("product", "ADIDAS ORIGINAL");*/
List<HashMap<String,String>>data= getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//mounikadata//purchaseorder.json");
return new Object[][] {{data.get(0)},{data.get(1)}};

}
}