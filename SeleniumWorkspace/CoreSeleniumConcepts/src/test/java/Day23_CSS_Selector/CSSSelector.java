package Day23_CSS_Selector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelector {

	public static void main(String[] args) 
	{
		
//------------------------------------------------------------------------------------------------------------------------

		// CSS - Cascading Style Sheet
		
		// Option/Combination is CSS Selector
		
		//			[Combination]							[Syntax]
	
		// 1. tagName and id						By.CSSSelector(tagName#id);
		// 2. tagName and class						By.CSSSelector(tagName.className);
		// 3. tagName and attribute					By.CSSSelector(tagName[attributeName=attributeValue);
		// 4. tagName and class and attribute		By.CSSSelector(tagName.className[attributeName = attributeValue]);
		
//------------------------------------------------------------------------------------------------------------------------

//		Creating WebDriver object to open browser and opening URL, also maximizing the window

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/");
		
//------------------------------------------------------------------------------------------------------------------------	
		
//		Locating elements using CSSSelector
		
//		1. tagName with id
		driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("iPhone");
		
//		Here we can remove the tagName as it can be optional
		driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("iPhone");

//------------------------------------------------------------------------------------------------------------------------
		
//		2. tagName with className:
		driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("T-shirts");
		
//		Here also tagName can be removed as it can be optional in above CSSSelector
		driver.findElement(By.cssSelector(".search-box-text")).sendKeys("T-shirts");
		
//------------------------------------------------------------------------------------------------------------------------
		
//		3. tagName with attributes
		driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("Iphone");
		
//		Here also we can remove tagName
		driver.findElement(By.cssSelector("[placeholder='Search store']")).sendKeys("macBook");
		
//------------------------------------------------------------------------------------------------------------------------
		
//		4. tagName with class and Attribute:
		driver.findElement(By.cssSelector("input.search-box-text[name = \"q\"]")).sendKeys("TShirts");
		
//		without tagName:
		driver.findElement(By.cssSelector(".search-box-text[name = \"q\"]")).sendKeys("macBook");

//------------------------------------------------------------------------------------------------------------------------
		
	}

}
