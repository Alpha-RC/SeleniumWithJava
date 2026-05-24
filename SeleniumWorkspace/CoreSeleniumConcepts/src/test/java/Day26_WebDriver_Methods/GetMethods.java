package Day26_WebDriver_Methods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
//================================================================================================================
		
		// 1. get() method: this method us used to open the URL on browser
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	
		Thread.sleep(5000);
//================================================================================================================
	
		// 2. getTitle(): returns the title of the current opened page in String format:
		String title = driver.getTitle();
		System.out.println("Title of the page: " + title);
		
//================================================================================================================
		
		// 3. getCurrentUrl() : returns the current opened URL of the page in string format
		String curretnUrl = driver.getCurrentUrl();
		System.out.println("Current URL of the page: " + curretnUrl);
		
//================================================================================================================
		
		// 4. getPageSource(): returns the DOM of the web page:
		String pageSource = driver.getPageSource();
//		System.out.println("Page Source of the page");
//		System.out.println(pageSource);
		
//================================================================================================================
		
		// 5. getWindowHandles() - returns a unique ID of the opened window
		
		String windowID = driver.getWindowHandle();
		System.out.println("Current windowID: " + windowID);
		
//================================================================================================================
		
		// 6. getWindowHandles() - returns all the IDs of the current opened windows
		
//		Clicking on an element which will open another window in same browser:
//		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		
//		getWindowHandles() method will return a set of String
		Set<String> windowIDs = driver.getWindowHandles();
		
//		here Set collection from java is used to store instead of List, cause List allows duplicates and set dosent's
//		as window id will always be unique we are storing it into Set of String
		
//		We can use for each loop to access each Sting from Set collection "windowIDs"
		for (String string : windowIDs) 
		{
			System.out.println(string);
		}
		
//		We can directly print the Set<String> variable using System.out.println
		System.out.println(windowID);
		
//		In above case when we click on inkText and new window opened
//		our WebDriver i.e. driver is still focused on the first opened window and its not focusing on the current
//		new opened window
		
//================================================================================================================
		
//		Now if we want to close the opened window then we can use close() method on WebDriver which will close the current
//		focused window
		
		driver.close();
		
//		&
		
//		quit() method is used to close all the opened windows.
		
		driver.quit();
		
//================================================================================================================
		
//		All above get methods will apply only on Browser that means we need to apply it on our WebDriver 'driver'
	}

}
