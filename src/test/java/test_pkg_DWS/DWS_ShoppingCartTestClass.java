package test_pkg_DWS;

import org.testng.annotations.Test;

import base_pkg_DWS.DWS_BaseClass;
import page_pkg_DWS.DWS_ShoppingCartPageClass;

public class DWS_ShoppingCartTestClass extends DWS_BaseClass{
	@Test
	public void ShoppingCart() throws InterruptedException {
		test = extent.createTest("Demo Web Store Shopping Cart Page Test");

		DWS_ShoppingCartPageClass Shop=new DWS_ShoppingCartPageClass(driver);
		Shop.ClickLogin();
		Shop.Login("akhiabc1@gmail.com", "Abc@123");
		Thread.sleep(2000);
		Shop.AddToCart();
		Shop.Remove();
		Thread.sleep(2000);
		Shop.Quantity("3");
		Shop.CartCount();
		Thread.sleep(2000);
		Shop.MouseHover();
		Thread.sleep(2000);
		Shop.Coupon("Flat50");
		Thread.sleep(2000);
		Shop.GiftCoupon("Flat50");
		Thread.sleep(2000);
		Shop.Country("665591");
		Thread.sleep(2000);
		Shop.Checkout();
		Shop.Check("Chennai", "Nungampakkam", "Chennai", "620001", "9876543210", "123-1234");
		Thread.sleep(2000);
		Shop.Checkout2();
	}

}



