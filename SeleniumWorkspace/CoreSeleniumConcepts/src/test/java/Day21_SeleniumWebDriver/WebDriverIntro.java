package Day21_SeleniumWebDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
	Test case:
	1. Launch Browser Chrome
	2. Open URL: https://demo.opencart.com
	3. Validate title should be "Your Store"
	4. Close browser
*/

public class WebDriverIntro {

	public static void main(String[] args) 
	{
		
//		1. Launch Browser Chrome:
		
//		ChromeDriver driver = new ChromeDriver(); // ChromeDriver class have one default constructor and upon object
												  // creation it will get called and this constructor will open chrome
												  // browser.
//		We can create object like below also
		WebDriver driver = new ChromeDriver();	
		
//		to maximize the browser:
		driver.manage().window().maximize();
		
//		2. Open URL: https://demo.opencart.com
		driver.get("https://demo.nopcommerce.com/"); // get method of WebDriver interface is used to give URL which will
													 // be open in browser
		
//		3. Validate title should be "Home page title": 
		
		String title = driver.getTitle(); // getTitle method is used to get the title of the page, it will return String
		
		if(title.equals("Home page title")) 
		{
			System.out.println("Test Passed");
		}
		else
		{
			System.out.println("Test Failed");
		}
		
		System.out.println("Title of the page: "+title );
		
//		4. Close browser
//		driver.close();
		driver.quit();
	}

}
