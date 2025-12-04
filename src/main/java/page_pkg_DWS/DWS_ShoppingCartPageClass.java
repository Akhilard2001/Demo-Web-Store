package page_pkg_DWS;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import base_pkg_DWS.DWS_BaseClass;

public class DWS_ShoppingCartPageClass extends DWS_BaseClass{

	WebDriver driver;
	@FindBy(linkText = "Log in")WebElement Login;
	@FindBy(id = "Email")WebElement Email;
	@FindBy(id = "Password")WebElement Password;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[5]/input")WebElement LoginBtn;
	@FindBy(linkText = "Log out")WebElement logout;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[3]/div/div/div[3]/div[3]/div/div[2]/h2/a")WebElement Laptop;
	@FindBy(id = "add-to-cart-button-31")WebElement CartBtn;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[3]/div/div/div[3]/div[4]/div/div[2]/h2/a")WebElement Computer1;
	@FindBy(id = "add-to-cart-button-72")WebElement CartBtn1;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[3]/div/div/div[3]/div[5]/div/div[2]/h2/a")WebElement Computer2;
	@FindBy(id = "product_attribute_16_3_6_18")WebElement HDD;
	@FindBy(id = "add-to-cart-button-16")WebElement CartBtn2;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[3]/div/div/div[3]/div[6]/div/div[2]/h2/a")WebElement Computer3;
	@FindBy(xpath = "//*[@id=\"add-to-cart-button-74\"]")WebElement CartBtn3;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[3]/div/div/div[3]/div[7]/div/div[2]/h2/a")WebElement Computer4;
	@FindBy(id = "product_attribute_75_5_31_96")WebElement Slow;
	@FindBy(id = "add-to-cart-button-75")WebElement CartBtn4;
	@FindBy(xpath = "//*[@id=\"topcartlink\"]/a/span[1]")WebElement ShoppingCart;
	@FindBy(name = "removefromcart")WebElement Remove;
	@FindBy(xpath = "//input[contains(@name,'itemquantity')]")WebElement Quantity;
	@FindBy(id = "bar-notification")WebElement Notification;
	@FindBy(xpath = "//*[@id=\"topcartlink\"]/a/span[2]")WebElement CartCount;
	@FindBy(xpath = "//*[@id=\"flyout-cart\"]/div/div[4]/input")WebElement GoToCart;
	@FindBy(id = "flyout-cart")WebElement MiniCart;
	@FindBy(name = "discountcouponcode")WebElement CouponCode;
	@FindBy(name = "applydiscountcouponcode")WebElement Apply;
	@FindBy(xpath = "//div[@class=\"message\"]")WebElement ErrorCodeMessage;
	@FindBy(name = "giftcardcouponcode")WebElement GiftCardCode;
	@FindBy(name = "applygiftcardcouponcode")WebElement ApplyGiftCard;
	@FindBy(xpath = "//div[@class=\"message\"]")WebElement GiftCodeMessage;
	@FindBy(id = "CountryId")WebElement Country;
	@FindBy(id= "StateProvinceId")WebElement State;
	@FindBy(id = "ZipPostalCode")WebElement PostalCode;
	@FindBy(name = "estimateshipping")WebElement EstShippingBtn;
	@FindBy(xpath = "//ul[@class=\"shipping-results\"]")WebElement ShippingResult;
	@FindBy(id = "termsofservice")WebElement CheckBox;
	@FindBy(id = "checkout")WebElement Checkout;
	@FindBy(id = "New Address")WebElement NewAddress;
	@FindBy(id = "BillingNewAddress_CountryId")WebElement CountryID;
	@FindBy(id = "BillingNewAddress_City")WebElement City;
	@FindBy(id = "BillingNewAddress_Address1")WebElement Address1;
	@FindBy(id = "BillingNewAddress_Address2")WebElement Address2;
	@FindBy(id = "BillingNewAddress_ZipPostalCode")WebElement Zipcode;
	@FindBy(id = "BillingNewAddress_PhoneNumber")WebElement Phone;
	@FindBy(id = "BillingNewAddress_FaxNumber")WebElement Fax;
	@FindBy(id = "PickUpInStore")WebElement PickUpCheckBox;
	@FindBy(id = "billing-address-select")WebElement SelectAddress;
	@FindBy(xpath = "//input[@value='Continue' and contains(@class,'new-address-next-step-button')]")WebElement ContinueBtn1;
	@FindBy(xpath = "//input[@onclick='Shipping.save()']")WebElement ContinueBtn2;
	@FindBy(xpath = "//input[@onclick='PaymentInfo.save()']")WebElement ContinueBtn4;
	@FindBy(id = "co-payment-info-form")WebElement CODinfo;
	@FindBy(id = "paymentmethod_0")WebElement COD;
	@FindBy(xpath = "//*[@id=\"payment-method-buttons-container\"]/input") WebElement ContinueBtn3;
	@FindBy(xpath = "//*[@id=\"checkout-confirm-order-load\"]/div/div[2]]") WebElement OrderSummary;
	@FindBy(xpath = "//*[@id=\"confirm-order-buttons-container\"]/input") WebElement Confirm;
	@FindBy(xpath = "//strong[text()=\"Your order has been successfully processed!\"]")WebElement OrderConfirmMsg;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div/div/div[2]/div/div[2]/input")WebElement Continue5;

	public DWS_ShoppingCartPageClass(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void ClickLogin() {
		Login.click();
	}

	public void Login(String Mail,String Pswd) {
		Email.sendKeys(Mail);
		Password.sendKeys(Pswd);
		LoginBtn.click();
	}

	public void AddToCart() throws InterruptedException {
		Laptop.click();
		CartBtn.click();
		Thread.sleep(2000);
		System.out.println("Message After Adding To Cart=" + Notification.getText());
		System.out.println(" ");
		Thread.sleep(2000);
		driver.navigate().back();
		Computer1.click();
		CartBtn1.click();
		driver.navigate().back();
		Computer2.click();
		HDD.click();
		CartBtn2.click();
		driver.navigate().back();
		Computer3.click();
		CartBtn3.click();
		driver.navigate().back();
		Computer4.click();
		Slow.click();
		CartBtn4.click();
		ShoppingCart.click();

	}
	public void Remove() throws InterruptedException {
		Remove.click();
		Remove.sendKeys(Keys.ENTER);
	}

	public void Quantity(String Num) throws InterruptedException {
		Quantity.click();
		Quantity.clear();
		Quantity.sendKeys(Num);
		Quantity.sendKeys(Keys.ENTER);
	}

	public void CartCount() throws InterruptedException {
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		System.out.println("Items in the cart = "+ CartCount.getText());
		System.out.println(" ");
	}
	public void MouseHover() throws InterruptedException {
		Actions action=new Actions(driver);
		//WebElement login=driver.findElement(By.xpath("//a[@title=\"Login\"][@href=\"/account/login?ret=/\"]"));
		action.moveToElement(ShoppingCart).perform();
		System.out.println("Product Details in MiniCart");
		System.out.println("=============================");
		System.out.println(MiniCart.getText());
		GoToCart.click();
		Thread.sleep(2000);
		System.out.println(" ");
	}
	public void Coupon(String coupon) throws InterruptedException {
		CouponCode.sendKeys(coupon);
		Apply.click();
		Thread.sleep(1500);
		System.out.println("Error Coupon Code = " + ErrorCodeMessage.getText());
		System.out.println(" ");
	}
	public void GiftCoupon(String giftcoupon) throws InterruptedException {
		GiftCardCode.sendKeys(giftcoupon);
		ApplyGiftCard.click();
		Thread.sleep(2000);
		System.out.println("Error Gift Code = " + GiftCodeMessage.getText());
		System.out.println(" ");
	}
	public void Country(String Postal) throws InterruptedException {
		//Select dropdown=new Select(driver.findElement(By.id("CountryId")));
		Select dropdown1=new Select(Country);
		dropdown1.selectByVisibleText("India");
		//Country.click();
		Thread.sleep(2000);
		Select dropdown2=new Select(State);
		dropdown2.selectByValue("0");
		Thread.sleep(2000);
		PostalCode.sendKeys(Postal);
		EstShippingBtn.click();
		Thread.sleep(2000);
		System.out.println("Shipping Result = "+ShippingResult.getText());
		System.out.println(" ");
		Thread.sleep(2000);
		CheckBox.click();
		Checkout.click();
		Thread.sleep(2000);


	}
	public void Checkout() throws InterruptedException {

		Thread.sleep(2000);
		Select dropdown=new Select(CountryID);
		dropdown.selectByValue("41");
		Thread.sleep(2000);
	}
	public void Check(String city,String address1,String address2,String zipcode,String phone,String fax) throws InterruptedException {
		City.sendKeys(city);
		Address1.sendKeys(address1);
		Address2.sendKeys(address2);
		Zipcode.sendKeys(zipcode);
		Phone.sendKeys(phone);
		Fax.sendKeys(fax);
		ContinueBtn1.click();
		Thread.sleep(2500);
	}
	public void Checkout2() throws InterruptedException {
		//Thread.sleep(2000);
		PickUpCheckBox.click();
		Thread.sleep(2000);
		ContinueBtn2.click();
		Thread.sleep(2000);
		COD.click();
		ContinueBtn3.click();
		Thread.sleep(2000);
		System.out.println("COD Info = "+ CODinfo.getText()); 
		System.out.println(" ");
		Thread.sleep(2000);
		ContinueBtn4.click();
		Thread.sleep(2000);
		//System.out.println("Order Summary = "+ OrderSummary.getText());
		//System.out.println(" ");
		//Thread.sleep(2000);
		Confirm.click();
		Thread.sleep(2000);
		//System.out.println("Order Confirmation Message = " + OrderConfirmMsg.getText());
		//System.out.println(" ");
		Thread.sleep(2000);
		Continue5.click();


	}
}

