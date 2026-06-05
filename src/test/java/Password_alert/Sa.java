package Password_alert;

import org.openqa.selenium.By; 
import org.openqa.selenium.chrome.ChromeDriver;

public class Sa {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Admin\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		// TODO Auto-generated method stub
//		Test case
//		1.Verify that the user can able to go login page
//		2.verify that the user can able to enter the username
//		3.verify that the user can able to enter the password
//		4.verify that the user can able to click the login button
//		5.verify that the user can able to go to the homepage
driver.findElement(By.id("user-name")).sendKeys("standard_user");
driver.findElement(By.name ("password")).sendKeys("secret_sauce");
driver.findElement(By.id("login-button")).click();
driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
		
	}
}
