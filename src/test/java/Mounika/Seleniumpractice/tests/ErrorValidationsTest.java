package Mounika.Seleniumpractice.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Mounika.Seleniumpractice.pageobjects.CataloguePage;
import mounikaTestComponents.BaseTest;

public class ErrorValidationsTest extends BaseTest{

	@Test
	public void errorValidate() { 
	
		String productname= "ZARA COAT 3";
		CataloguePage cataologuePage=landingpage.loginApplication("patillmounikaa@gmail.com","Sudhakarr77$"); 
		Assert.assertEquals("Incorrect email  password.",landingpage.geterrormessage());
	
	
	
	}
}
