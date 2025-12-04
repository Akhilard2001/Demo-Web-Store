
package test_pkg_DWS;

import org.testng.annotations.Test;

import base_pkg_DWS.DWS_BaseClass;
import page_pkg_DWS.DWS_RegisterPageClass;
import util_pkg_DWS.Util_Class;

public class DWS_RegisterTestClass extends DWS_BaseClass {

	@Test
	public void Registration() throws InterruptedException {
		test = extent.createTest("Demo Web Store Register Page Test");

		String xl = "C:\\Users\\Akhila Aravind\\Downloads\\DemoWebShop.xlsx";
		String Sheet = "Register";

		int rowCount = Util_Class.getRowCount(xl, Sheet);
		System.out.println("Row Count = " + rowCount);

		for (int i = 1; i <= rowCount; i++) {

			DWS_RegisterPageClass reg = new DWS_RegisterPageClass(driver);
			reg.ClickRegisterBtn();

			String fname = Util_Class.getCellValue(xl, Sheet, i, 0);
			String lname = Util_Class.getCellValue(xl, Sheet, i, 1);
			String mail = Util_Class.getCellValue(xl, Sheet, i, 2);
			String pswd = Util_Class.getCellValue(xl, Sheet, i, 3);
			String cnfpswd = Util_Class.getCellValue(xl, Sheet, i, 4);

			System.out.println(fname + " " + lname + " | " + mail);

			reg.register(fname, lname, mail, pswd, cnfpswd);
			Thread.sleep(2000);

			String act_url = driver.getCurrentUrl();

			if (act_url.contains("registerresult")) {
				// SUCCESS
				System.out.println("Registration Success: " + reg.SuccessMessage().getText());
				reg.logout();
			} 
			else {
				// ERROR (existing email)
				System.out.println("Registration Failed: " + reg.ErrorMessage().getText());

				// navigate back to home manually
				driver.get("https://demowebshop.tricentis.com/");
			}

			Thread.sleep(1500);
		}
	}
}



