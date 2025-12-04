package test_pkg_DWS;

import org.testng.annotations.Test;

import base_pkg_DWS.DWS_BaseClass;
import page_pkg_DWS.DWS_FooterPageClass;

public class DWS_FooterTestClass extends DWS_BaseClass{
	@Test
	public void FooterVerification() {
		test = extent.createTest("Demo Web Store Register Page Test");

		DWS_FooterPageClass foot=new DWS_FooterPageClass(driver);
		foot.Verify_FooterMenu();

	}

}
