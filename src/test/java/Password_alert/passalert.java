package Password_alert;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class passalert {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\Admin\\\\Downloads\\\\chromedriver-win64 (2)\\\\chromedriver-win64\\\\chromedriver.exe");
		ChromeOptions op = new ChromeOptions();
		HashMap<String, Object> prefs = new HashMap<>();
		
		prefs.put("credentials_enable_service", false);
		prefs.put("profile.password_manager_enabled", false);
		prefs.put("profile_password_manager_leak_detection", false);
		
		op.setExperimentalOption("prefs", prefs);
		
		op.addArguments("--guest");
		op.addArguments("--disable-save-password-bubble");
		op.addArguments("--disable-notifications");

		ChromeDriver driver = new ChromeDriver(op);
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		WebElement username = driver.findElement(By.id("user-name"));
		username.sendKeys("standard_user");
		
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("secret_sauce");
		
		WebElement login = driver.findElement(By.xpath("//*[@id=\"login-button\"]"));
		login.click();
		
     	//driver.switchTo().alert().accept();
		
 	}

}
