package SrikanthSeleniumFramework.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import SrikanthSeleniumFramework.TestComponents.BaseTest;
import SrikanthSeleniumFramework.pageobjects.CartPage;
import SrikanthSeleniumFramework.pageobjects.CheckoutPage;
import SrikanthSeleniumFramework.pageobjects.ConfirmationPage;
import SrikanthSeleniumFramework.pageobjects.LandingPage;
import SrikanthSeleniumFramework.pageobjects.OrderPage;
import SrikanthSeleniumFramework.pageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest{
	String productName = "ZARA COAT 3";	
	
	@Test(dataProvider="getData", groups = {"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException 
	{
			
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCartPage();
		 
		Assert.assertTrue(cartPage.VerifyProductDisplay(input.get("product")));
		//Boolean match = cartPage.VerifyProductDisplay(productName);
		//Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}
	
	@Test(dependsOnMethods= {"submitOrder"})
	public void OrderHistoryTest()
	{
		ProductCatalogue productCatalogue = landingPage.loginApplication("Shree14@gmail.com","Sweety@25");
		OrderPage ordersPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.VerifyOrderDisplay(productName));
	}
	 
	
	

	@DataProvider
	public Object[][] getData() throws IOException 
	{

		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\SrikanthSeleniumFramework\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)}, {data.get(1)}};
		
		
	}
//	@DataProvider
//	public Object[][] getData() 
//	{
//		return new Object[][] {{"Shree14@gmail.com", "Sweety@25", "ZARA COAT 3"},{"Sweety25@gmail.com", "Sriku@14", "ZARA COAT 3" } };
//	}
	
//	HashMap<String,String> map = new HashMap<String, String>();
//	map.put("email","Shree14@gmail.com");
//	map.put("password","Sweety@25");
//	map.put("product","ZARA COAT 3");
//	
//	HashMap<String,String> map1 = new HashMap<String, String>();
//	map1.put("email","Sweety25@gmail.com");
//	map1.put("password","Sriku@14");
//	map1.put("product","ZARA COAT 3"); 
	
}
