package TestCase;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Base.TestBase;
import Pages.TestPages;

public class LoginTest extends TestBase {
	TestPages obj;
	@BeforeClass
	public void login() {
		obj= new TestPages(driver);
	}
	@Test
	public void LoginTest() {
		obj.setUname("Admin");
		obj.setPasswrd("admin123");
		obj.setSubmit();
	}
	
	
}
