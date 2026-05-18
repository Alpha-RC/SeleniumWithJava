package Day24_XPath_Locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathDemo {

	public static void main(String[] args) 
	{

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
//---------------------------------------------------------------------------------------------------------------------------
//		There are 2 types of xpath
//		1. Absolute xpath(full xpath)
//		2. Relative xpath(partial xpath)
	
//		xPath locator: syntax--> By.xpath("//tagName or * [@attributeName = 'attributeValue']")
	
//---------------------------------------------------------------------------------------------------------------------------

//		1. xpath with with attributes:
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("iPhone");
		
//---------------------------------------------------------------------------------------------------------------------------

//		2.xpath with multiple attributes:
		driver.findElement(By.xpath("//input[@name='search'][@placeholder = 'Search']")).sendKeys("macBook");

//---------------------------------------------------------------------------------------------------------------------------

//		3. xpath with 'and' , 'or' operators:
		
//			3.1: using 'and': and means both the conditions should pass
			driver.findElement(By.xpath("//input[@name = 'search' and @placeholder = 'Search']")).sendKeys("T-shirts");
//			In Above xpath -  name and placeholder both should be matched then only it will locate the element.
		
//			3.2: using 'or':
			driver.findElement(By.xpath("//input[@name='search' or @placeholder = 'Search']")).sendKeys("Samsung");
//			In Above xpath -  any one name or placeholder should be matched then it can locate the element , it will locate
//			the element if both are matched

//---------------------------------------------------------------------------------------------------------------------------

//		4. xpath with Text() method: this method is used to locate the element which have inner texts
			
//			for e.g:
//			<a href="https://tutorialsninja.com/demo/index.php?route=common/home">Qafox.com</a>
//																					  ^ 
//																					  |
//																				  Inner Text
			
//		inner text means the value between the two tags - it can be a normal tex or a link texts
		
//		driver.findElement(By.xpath("//a[text() = 'MacBook']")).click();
		
//		Some common get methods of WebElement interface
		System.out.println(driver.findElement(By.xpath("//h3[text() = 'Featured']")).getText());
		
		boolean displayStatus = driver.findElement(By.xpath("//h3[text() = 'Featured']")).isDisplayed();
		System.out.println(displayStatus);
		
		
//---------------------------------------------------------------------------------------------------------------------------
		
//		4. xpath with contains() method: contains method asks for 2 parameters, attribiteName and attributeValue
//			here, attributeValue can be a partial value and it can be substring of attributeValue
		
//		syntax--> By.xpath( "//tagName[contains(@attributeName , 'attributeValue')]" );
		
//		e.g.:
		driver.findElement(By.xpath("//input[contains(@placeholder,'Search')]")).sendKeys("Iphone");
		driver.findElement(By.xpath("//input[contains(@placeholder,'arch')]")).sendKeys("Iphone");
		
//---------------------------------------------------------------------------------------------------------------------------
		
//		5. xpath with start-with() method: start-with need 2 prameters, attributeName and attributeValue
//		   here, attributeValue can be a partial value but it must starts from first letter of the attributeValue
		
//		syntax--> By.xpath("//tagName[starts-with(@attributeName , 'attributeValue')]");
		
		driver.findElement(By.xpath("//input[starts-with(@placeholder , 'Sea')]")).sendKeys("starts-with");
		
//---------------------------------------------------------------------------------------------------------------------------
		
//		Note: contains and starts-with method are mainly used for dynamic attributes, 
//			  dynamic means whoose values keep changing.
		
//---------------------------------------------------------------------------------------------------------------------------
		
//		6. chained xpath
		
//		chained xpath is combination of relative and relative or relative and absolute xpath's
		
//		e.g:
//		<div id="logo">          
//			<h1>
//				<a> Qafox.com </a>
//			</h1>
//		</div>
		
//		lets suppose that we have to navigate to anchor tags inner text 'Qafox.com'
//		now for anchor tag we dont have any attributes to track, we have inner text but there is another tag which
//		contains same inner text, so writing //*[text() = 'Qafox.com'] will not find above element
		
//		so it this case we can take help of chained xpath
//		so with the help of parent elements of anchor tag we can navigate to Qafox.com
		
//		so now we can write xpath for div who have one attribute as id="logo" and then we can use absolute xpath to reach
//		anchor tag like /h1/a
		
		driver.findElement(By.xpath("//div[@id = 'logo']/h1/a")).click();
		
//---------------------------------------------------------------------------------------------------------------------------
	}

}
