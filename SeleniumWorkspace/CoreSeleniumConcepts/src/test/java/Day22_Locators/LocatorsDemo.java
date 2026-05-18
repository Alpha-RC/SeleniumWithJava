package Day22_Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {

	public static void main(String[] args) {
		
//		Creating WebDriver Object to open browser:
		WebDriver driver = new ChromeDriver();
		
//		maximizing window:
		driver.manage().window().maximize();
		
//		opening URL on above opened browser:
		driver.get("https://tutorialsninja.com/demo/");		
		
//		Here driver is an instance which will always be pointing to the opened browser:
//		findElement is a webDriver method which will return a WebElement type of variable/instance.
//		findElement asks for a variable whose type is 'By'
		
//		By is a class which is used to locate the element 
		
//		it contains various methods like name, id, className, tagName, linkText, partialLinkText, cssSelector, xPath
		
//		cssSelector and xPath are customized locators and other are basically direct attribute name of element in DOM
//		so we can use these methods to locate element.
		
//-----------------------------------------------------------------------------------------------------------------------
//		Locating elements:
//-----------------------------------------------------------------------------------------------------------------------

//		1. name locator:
		WebElement searchBox =  driver.findElement(By.name("search"));
		searchBox.sendKeys("iPhone"); // sendKeys is one of the method in WebElement, it is used to send a value to any
									  // element like search box
		
//		we can also directly send the keys without storing the element in WebElement variable/instance/object reference
//		like below
		driver.findElement(By.name("search")).sendKeys("iPhone");

//-----------------------------------------------------------------------------------------------------------------------

//		2. id locator:
		WebElement logo =  driver.findElement(By.id("logo"));
		boolean isLogoPresent = logo.isDisplayed();
		System.out.println("is Logo displayed: " + isLogoPresent);
		
		System.out.println("is logo displayed: " + driver.findElement(By.id("logo")).isDisplayed());
				
//		id and name are attribute of elements
		
//-----------------------------------------------------------------------------------------------------------------------

//		3. linkText locator:
		
//		linkText is actually a value of an element
		
//		e.g:
//      -----------------------------------------------------------------------------------------------		
//      |																								|
//      |		<a href = "https://tutorialsninja.com/demo/">   click </a>                              |
//      |		 ^  ^                                             ^                                     |
//      |		 |  |                                             |                                     |
//      |		 |  ---> this is a attribute of 'a' tag           ---> click is value of element 'a'    |
//      |		 |                  																    |
//      |		 |  																				    |
//      |		 ---> here a is anchor tag which is basically means a element for webDriver.		    |
//      |																							    |
//       -----------------------------------------------------------------------------------------------
			
//		in above e.g anchor tag is used to append url for its value 'click' which is called as linkText in terms 
//		of selenium.

		driver.findElement(By.linkText("Tablets")).click(); //--> click is method of WebElement 
		
//-----------------------------------------------------------------------------------------------------------------------

//		4. partialLinkText locator:
		
		driver.findElement(By.partialLinkText("Product Compare")).click(); // here we are just sending the partial value
																		   // of a tag
		
//-----------------------------------------------------------------------------------------------------------------------
		
//		5. className locator:
		
//		this locator is mainly used to locate multiple web element at one
		
//		to find multiple elements we have findElements method from webDriver interface and to find single element we use
//		findElement method
		
		driver.findElements(By.className("dropdown"));
		
//		above method will return list of web-elements which we can store in a variable o type List<webElement>
		
		List<WebElement> dropdowns = driver.findElements(By.className("dropdown"));
		
		System.out.println("Number of dropdown Elements present on page: "+dropdowns.size());
		
//-----------------------------------------------------------------------------------------------------------------------
		
//		6. tagName locator:
		List<WebElement> anchorTags = driver.findElements(By.tagName("a"));
		
		System.out.println("Number of anchor tags present on page: " + anchorTags.size());
		
		List<WebElement> imagesTags	= driver.findElements(By.tagName("img"));
		System.out.println("Number of anchor tags present on page: " + imagesTags.size());
		
//-----------------------------------------------------------------------------------------------------------------------

	}

}
