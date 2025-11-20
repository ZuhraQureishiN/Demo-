package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TestPages {
	WebDriver driver;
	public TestPages(WebDriver driver) {
		this.driver=driver;
		}
	public void setUname(String uname) {
		WebElement user=driver.findElement(By.xpath("//input[@name='username']"));
		user.sendKeys(uname);
	}
	public void setPasswrd(String password) {
		WebElement passwrd=driver.findElement(By.xpath("//input[@name='password']"));
		passwrd.sendKeys(password);
	}
	public void setSubmit() {
		WebElement login=driver.findElement(By.xpath("//button[@type='submit']"));
		login.click();
		}
}
