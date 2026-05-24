package Day26_WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserMethods {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		Thread.sleep(5000);
		
//		in above case when clicked on element, it will open a new window in browser. 
//		But the driver will be focused on first opened window only
		
		driver.close(); //--> this will close single browser window wherever your driver is focused.
		
		driver.quit();  //--> this will close all the browser window

	}

}
