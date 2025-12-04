package page_pkg_DWS;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DWS_HomepagePageClass {
	WebDriver driver;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[1]/div[1]/a/img")WebElement Logo;
	@FindBy(xpath = "//a[text()=\"Register\"]")WebElement Register;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[1]/div[2]/div[1]/ul/li[2]/a")WebElement Login;
	@FindBy(xpath = "//*[@id=\"topcartlink\"]/a/span[1]")WebElement ShoppingCart;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[1]/div[2]/div[1]/ul/li[4]/a")WebElement Wishlist;
	@FindBy(id = "small-searchterms")WebElement Search;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[1]/div[3]/form/input[2]")WebElement SearchButton;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[2]/ul[1]/li[1]/a")WebElement Books;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[2]/ul[1]/li[2]/a")WebElement Computers;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[2]/ul[1]/li[3]/a")WebElement Electronics;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[2]/ul[1]/li[4]/a")WebElement ApparelShoes;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[2]/ul[1]/li[5]/a")WebElement DigitalDownloads;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[2]/ul[1]/li[6]/a")WebElement Jewellery;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[2]/ul[1]/li[7]/a")WebElement GiftCards;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[1]")WebElement LeftBox;
	@FindBy(id = "newsletter-email")WebElement NewsletterMail;
	@FindBy(id = "newsletter-subscribe-button")WebElement NewsSubButton;
	@FindBy(id = "newsletter-result-block")WebElement NewsMsg;
	@FindBy(xpath = "//div[contains(@class,'newsletter-result-block')]")WebElement NewsResult;
	@FindBy(xpath = "//div[@class=\"block block-poll\"]")WebElement CommunityPoll;
	@FindBy(id = "pollanswers-1")WebElement Excellent;
	@FindBy(id = "vote-poll-1")WebElement VoteButton;
	@FindBy(id = "block-poll-vote-error-1")WebElement PollMsg;
	@FindBy(xpath = "//*[@id=\"nivo-slider\"]/div[2]/a[1]")WebElement PreviousButton;
	@FindBy(xpath = "//*[@id=\"nivo-slider\"]/div[2]/a[2]")WebElement NextButton;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[3]/div/div/div[2]")WebElement Welcome;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[3]/div/div/div[3]")WebElement FeaturedProducts;
	@FindBy(xpath = "//h2[@class='product-title']/a[contains(text(),'$25 Virtual Gift Card')]")WebElement GiftCardProductLink;
	@FindBy(id = "add-to-cart-button-2")WebElement AddToCart;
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
	@FindBy(id = "bar-notification")WebElement BarNotification;
	@FindBy(id = "giftcard_2_RecipientName")WebElement RName;
	@FindBy(id = "giftcard_2_RecipientEmail")WebElement REmail;
	@FindBy(id = "giftcard_2_SenderName")WebElement SName;
	@FindBy(id = "giftcard_2_SenderEmail")WebElement SEmail;
	@FindBy(id = "giftcard_2_Message")WebElement GiftCardMessage;
	@FindBy(xpath = "/html/body/div[4]/div[1]")WebElement HomepageBody;

	public DWS_HomepagePageClass(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public WebElement verify_logo() {
		return Logo;
	}
	public WebElement verify_Register() {
		return Register;
	}
	public WebElement verify_Login() {
		return Login;
	}
	public WebElement verify_ShoppingCart() {
		return ShoppingCart;
	}
	public WebElement verify_Wishlist() {
		return Wishlist;
	}
	public WebElement verify_Search() {
		return Search;
	}
	public WebElement verify_SearchButton() {
		return SearchButton;
	}

	public void SearchItem() {
		Search.sendKeys("Camera");
		SearchButton.click();
	}
	public void ClickButtons() throws InterruptedException {
		Logo.click();
		Thread.sleep(1000);
		Register.click();
		Thread.sleep(1000);
		Login.click();
		Thread.sleep(1000);
		ShoppingCart.click();
		Thread.sleep(1000);
		Wishlist.click();
		Thread.sleep(1000);
		Search.click();
		Thread.sleep(1000);
		SearchButton.click();

		// Handle alert
		try {
			Alert alert = driver.switchTo().alert();
			Thread.sleep(1000);
			alert.accept();
		} catch (Exception e) {
			System.out.println("No alert present.");
		}
	}
	public void ClickMenus() throws InterruptedException {
		// If alert is still present, handle it
		try {
			Alert alert = driver.switchTo().alert();
			alert.accept();
		} catch (Exception e) {}

		Books.click();
		Thread.sleep(1000);
		Computers.click();
		Thread.sleep(1000);
		Electronics.click();
		ApparelShoes.click();
		Thread.sleep(1000);
		DigitalDownloads.click();
		Thread.sleep(1000);
		Jewellery.click();
		Thread.sleep(1000);
		GiftCards.click();
	}
	public void Spelling_Check() {
		WebElement Jewel=driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[2]/ul[1]/li[6]/a"));
		String JText=Jewel.getText();
		if(JText.equals("Jewellery")) {
			System.out.println("Jewellery Spelling Is Correct");
		}
		else {
			System.out.println("Jewellery Spelling is incorrect");
			System.out.println("  ");
		}


	}
	public void LeftBox() throws InterruptedException {
		System.out.println("Left side MenuBox = " + LeftBox.getText());
		Thread.sleep(1000);
		System.out.println("  ");
		Logo.click();
	}
	public void NewsLetter() throws InterruptedException {
		NewsletterMail.click();
		NewsSubButton.click();
		Thread.sleep(1000);
		System.out.println("Empty Mail NewsLetter Message = " + NewsMsg.getText());
		System.out.println("  ");
		Thread.sleep(1000);
	}

	public void SetMail(String Email) throws InterruptedException {
		NewsletterMail.clear();
		NewsletterMail.sendKeys(Email);
		NewsSubButton.click();
		Thread.sleep(2000);
		System.out.println("NewsLetter Message after entering Email= " + NewsResult.getText());
		System.out.println("  ");
	}

	public void CommunityPoll() throws InterruptedException {
		System.out.println(CommunityPoll.getText());
		Excellent.click();
		VoteButton.click();
		Thread.sleep(2000);
		System.out.println("Poll Message = " + PollMsg.getText());
		System.out.println("  ");
	}
	public void PrevNext_Functionality() {
		PreviousButton.click();
		NextButton.click();
	}
	public void WelcomeMessage() {
		System.out.println("Welcome Message = " + Welcome.getText());
		System.out.println("  ");
	}
	public void FeaturedProducts() {
		System.out.println("Featured Products = " + FeaturedProducts.getText());
		System.out.println("  ");
	}
	public void AddToCart() throws InterruptedException {
		GiftCardProductLink.click();
		Thread.sleep(2000);
		AddToCart.click();
		Thread.sleep(2000);
		System.out.println("Bar Notification to enter Details = " + BarNotification.getText());
		System.out.println("  ");
	}
	public void AddToCart1(String Name1,String Email1,String Name2,String Email2,String Message) throws InterruptedException {
		RName.sendKeys(Name1);
		REmail.sendKeys(Email1);
		SName.sendKeys(Name2);
		SEmail.sendKeys(Email2);
		GiftCardMessage.sendKeys(Message);
		AddToCart.click();
	}

	public void AddToCart2() {
		Logo.click();
		Laptop.click();
		CartBtn.click();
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
	}
	public void VerifyAllLinks() {
		List<WebElement>links=HomepageBody.findElements(By.tagName("a"));

		int totallinks=links.size();
		System.out.println("Size = " + totallinks);
		for(int i=0;i<totallinks;i++) {
			String hrefvalue=links.get(i).getAttribute("href");
			verifylink(hrefvalue);
		}

	}
	private void verifylink(String hrefvalue) {
		// TODO Auto-generated method stub
		try {
			URI uri=new URI(hrefvalue);
			HttpURLConnection con=(HttpURLConnection)uri.toURL().openConnection();

			if(con.getResponseCode()==200) {
				System.out.println("Success Link: "+hrefvalue);
			}
			else {
				System.out.println("Broken Link: "+hrefvalue);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}

