package page_pkg_DWS;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DWS_FooterPageClass {
	WebDriver driver;
	@FindBy(xpath = "/html/body/div[4]/div[2]/div[1]")WebElement FooterMenu;

	public DWS_FooterPageClass(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this); // Important!
	}

	public void Verify_FooterMenu() {
		//List<WebElement>links=driver.findElements(By.tagName("a"));
		List<WebElement> links = FooterMenu.findElements(By.tagName("a"));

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
