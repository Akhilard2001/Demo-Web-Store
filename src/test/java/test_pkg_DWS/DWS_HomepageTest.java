package test_pkg_DWS;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import base_pkg_DWS.DWS_BaseClass;
import page_pkg_DWS.DWS_HomepagePageClass;

public class DWS_HomepageTest extends DWS_BaseClass{
	//DWS_HomepagePageClass home;
	@Test
	public void Click() throws InterruptedException, IOException {
		test = extent.createTest("Demo Web Store Home Page Test");

		DWS_HomepagePageClass home = new DWS_HomepagePageClass(driver);
		Assert.assertTrue(home.verify_logo().isDisplayed(),"Logo is not displayed");
		Assert.assertTrue(home.verify_Register().isDisplayed(),"Register is not displayed");
		Assert.assertTrue(home.verify_Login().isDisplayed(),"Login is not displayed");
		Assert.assertTrue(home.verify_ShoppingCart().isDisplayed(),"Shopping Cart is not displayed");
		Assert.assertTrue(home.verify_Wishlist().isDisplayed(),"Wishlist is not displayed");
		Assert.assertTrue(home.verify_Search().isDisplayed(),"Search is not displayed");
		Assert.assertTrue(home.verify_SearchButton().isDisplayed(),"Search button Cart is not displayed");

		home.SearchItem();
		Thread.sleep(2000);
		home.ClickButtons();
		home.ClickMenus();
		Thread.sleep(2000);
		home.Spelling_Check();
		Thread.sleep(2000);
		home.LeftBox();
		Thread.sleep(2000);
		home.NewsLetter();
		Thread.sleep(2000);
		home.SetMail("Abc123@gmail.com");
		Thread.sleep(2000);		
		home.CommunityPoll();
		Thread.sleep(2000);
		home.WelcomeMessage();
		Thread.sleep(2000);
		home.FeaturedProducts();
		Thread.sleep(2000);
		home.AddToCart();
		Thread.sleep(3000);
		home.AddToCart1("Abc","abc123@gmail.com","Def","def123@gmail.com","Best Of Luck");
		Thread.sleep(2000);
		home.AddToCart2();
		Thread.sleep(2000);
		home.VerifyAllLinks();
	}		

}
