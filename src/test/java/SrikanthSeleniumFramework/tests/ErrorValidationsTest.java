package SrikanthSeleniumFramework.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import SrikanthSeleniumFramework.TestComponents.BaseTest;
import SrikanthSeleniumFramework.TestComponents.Retry;
import SrikanthSeleniumFramework.pageobjects.CartPage;
import SrikanthSeleniumFramework.pageobjects.CheckoutPage;
import SrikanthSeleniumFramework.pageobjects.ConfirmationPage;
import SrikanthSeleniumFramework.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest{

	@Test(groups = {"ErrorHandling"},retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws IOException, InterruptedException 
	{
		//String productName = "ZARA COAT 3";			
		landingPage.loginApplication("Shree@gmail.com","Sweety@5");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		Assert.assertEquals("Incorrect email or password.",landingPage.getErrorMessage());
		}
	
	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException  
	{
		String productName = "ZARA COAT 3";		
		ProductCatalogue productCatalogue = landingPage.loginApplication("Sweety25@gmail.com","Sriku@14");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
		
		}
}
