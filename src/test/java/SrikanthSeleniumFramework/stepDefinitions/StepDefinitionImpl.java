package SrikanthSeleniumFramework.stepDefinitions;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import SrikanthSeleniumFramework.TestComponents.BaseTest;
import SrikanthSeleniumFramework.pageobjects.CartPage;
import SrikanthSeleniumFramework.pageobjects.CheckoutPage;
import SrikanthSeleniumFramework.pageobjects.ConfirmationPage;
import SrikanthSeleniumFramework.pageobjects.LandingPage;
import SrikanthSeleniumFramework.pageobjects.ProductCatalogue;

public class StepDefinitionImpl extends BaseTest{
	
	public LandingPage landingPage; 
	public ProductCatalogue productCatalogue;
	public ConfirmationPage confirmationPage;
	
	@Given("I landed on Ecommerce Page")
	public void  I_landed_on_Ecommerce_Page() throws IOException
	{
		landingPage = launchApplication();
	}
	
	@Given("^logged in with username (.+) and (.+)$")
	public void logged_in_username_and_password(String username, String password)
	{
		productCatalogue = landingPage.loginApplication(username, password);
	}
	
	@When("^I add product (.+) to Cart$")
	public void i_add_product_to_Cart(String productName) throws InterruptedException
	{
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
	}
	
	@When("Checkout (.+) and submit the order$")
	public void Checkout_submit_order(String productName)
	{
		CartPage cartPage = productCatalogue.goToCartPage();
		 
		Assert.assertTrue(cartPage.VerifyProductDisplay(productName));
		//Boolean match = cartPage.VerifyProductDisplay(productName);
		//Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		confirmationPage = checkoutPage.submitOrder();
	}
	@Then("{string} message is displayed on ConfrimationPage")
	public void message_displayed_ConfrimationPage(String string) 
	{
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
	}
}

