package page_pkg_DWS;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DWS_RegisterPageClass {

	WebDriver driver;

	public DWS_RegisterPageClass(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[text()='Register']") WebElement Register;
	@FindBy(id = "FirstName")WebElement FirstName;
	@FindBy(id = "LastName")WebElement LastName;
	@FindBy(id = "Email")WebElement Email;
	@FindBy(id = "Password")WebElement Password;
	@FindBy(id = "ConfirmPassword")WebElement ConfirmPassword;
	@FindBy(id = "register-button")WebElement RegisterBtn;
	@FindBy(linkText = "Log out")WebElement Logout;
	@FindBy(xpath = "//li[text()='The specified email already exists']")WebElement ExistMsg;
	@FindBy(xpath = "//div[@class='result']")WebElement SuccessMsg;

	public void ClickRegisterBtn() {
		Register.click();
	}

	public void register(String fname, String lname, String mail, String pass, String confPass) {
		FirstName.sendKeys(fname);
		LastName.sendKeys(lname);
		Email.sendKeys(mail);
		Password.sendKeys(pass);
		ConfirmPassword.sendKeys(confPass);
		RegisterBtn.click();
	}

	public WebElement ErrorMessage() {
		return ExistMsg;
	}

	public WebElement SuccessMessage() {
		return SuccessMsg;
	}

	public void logout() {
		Logout.click();
	}
}




