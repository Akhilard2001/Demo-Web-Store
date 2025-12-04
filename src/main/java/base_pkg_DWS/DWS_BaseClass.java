package base_pkg_DWS;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class DWS_BaseClass {
	public static WebDriver driver;
	public static ExtentSparkReporter reporter;//SET PATH AND CONFIGURATION
	public static ExtentReports extent;//GENERATE REPORT
	public static ExtentTest test;//LOG PREPARE
	protected String url="https://demowebshop.tricentis.com/";

	@BeforeTest
	public void BrowserSetUp() {

		reporter=new ExtentSparkReporter(".\\Reports\\swag.html");//SET PATH
		reporter.config().setDocumentTitle("Automation Report");
		reporter.config().setReportName("Functional Test");
		reporter.config().setTheme(Theme.STANDARD);

		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Hostname", "Localhost");
		extent.setSystemInfo("os", "Windows11");
		extent.setSystemInfo("Tester Name", "Akhila");
		extent.setSystemInfo("Browser Name", "Chrome");
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}
	@AfterMethod
	public void BrowserClose(ITestResult result) throws IOException {
		if(result.getStatus()==ITestResult.FAILURE) {
			test.log(Status.FAIL, "Test case failed is "+result.getName());
			test.log(Status.FAIL, "Test case failed is "+result.getThrowable());

			String screenshotpath=screenshotMethod(driver,result.getName());
			test.addScreenCaptureFromPath(screenshotpath);
		}
		else if(result.getStatus()==ITestResult.SKIP) {
			test.log(Status.SKIP,"Test case skipped is "+result.getName());
		}
		else if(result.getStatus()==ITestResult.SUCCESS) {
			test.log(Status.PASS,"Test case passed is "+result.getName());
		}
	}
	public static String screenshotMethod(WebDriver driver,String screenshotname) throws IOException {
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String destination=".//Reports//screenshot//"+screenshotname+".png";
		File dest = new File(destination);
		dest.getParentFile().mkdirs();//CREATES DIRECTORY IF MISSING
		FileHandler.copy(src, dest);

		return dest.getAbsolutePath();
	}
	@AfterTest
	public void tearDown() {
		extent.flush();
	}
}


