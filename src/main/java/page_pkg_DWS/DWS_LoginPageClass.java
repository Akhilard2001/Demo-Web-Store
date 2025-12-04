package page_pkg_DWS;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DWS_LoginPageClass {
	WebDriver driver;

	public DWS_LoginPageClass(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Log in")WebElement Login;
	@FindBy(id = "Email")WebElement Email;
	@FindBy(id = "Password")WebElement Password;
	@FindBy(xpath = "/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[5]/input")WebElement LoginBtn;
	@FindBy(linkText = "Log out")WebElement logout;
	public void ClickLogin() {
		Login.click();
	}

	public void Login(String Mail,String Pswd) {
		Email.sendKeys(Mail);
		Password.sendKeys(Pswd);
		LoginBtn.click();
	}
	public void logout() {
		logout.click();
	}


}
