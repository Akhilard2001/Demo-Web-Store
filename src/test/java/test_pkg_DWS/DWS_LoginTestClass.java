package test_pkg_DWS;

import org.testng.annotations.Test;

import base_pkg_DWS.DWS_BaseClass;
import page_pkg_DWS.DWS_LoginPageClass;
import util_pkg_DWS.Util_Class;

public class DWS_LoginTestClass  extends DWS_BaseClass{
	@Test
	public void Registration() throws InterruptedException {
		test = extent.createTest("Demo Web Store Login Page Test");

		String xl="C:\\Users\\Akhila Aravind\\Downloads\\DemoWebShop.xlsx";
		String Sheet="Login";

		int rowCount=Util_Class.getRowCount(xl, Sheet);
		System.out.println("Row Count = "+rowCount);

		//for(int j=0; j<cellCount; j+=2) {//EACH ROW SHOULD HAVE PAIRS OF VALUES(USERNAME,PASSWORD)
		//int cellCount = Util_Class.getCellCount(xl, Sheet, i);
		//System.out.println("Cell Count = "+cellCount);

		for(int i=1; i<=rowCount; i++) {

			//ENSURE j STARTS AT 0 AND LOOPS UNTIL cellCount TO PREVENT INDEX OUT OF BOUNDS.

			DWS_LoginPageClass log=new DWS_LoginPageClass(driver);
			log.ClickLogin();

			String Email=Util_Class.getCellValue(xl, Sheet, i, 0);
			String Pswd=Util_Class.getCellValue(xl, Sheet, i, 1);

			//PASS THE USERNAME AND PASSWORD TO THE METHOD
			log.Login(Email,Pswd);
			Thread.sleep(1000);

			log.logout();
			Thread.sleep(1000);

			driver.get("https://demowebshop.tricentis.com/");
		}
	}

}
