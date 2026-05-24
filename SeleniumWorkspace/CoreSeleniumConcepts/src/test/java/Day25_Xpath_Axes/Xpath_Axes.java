package Day25_Xpath_Axes;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Axes {

	public static void main(String[] args) 
	{
			
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		
	
//   --------------------		
//	|	 Xpath Axes:     |
//   --------------------

//=====================================================================================================================

//		1: self::
		WebElement selfNodeElement =  driver.findElement(By.xpath("//a[normalize-space()='iPhone']/self::*"));
		
		String selfNodeName = selfNodeElement.getTagName();
		System.out.println("Self Node: " + selfNodeName);

//=====================================================================================================================

//		2: parent::
		WebElement parentNodeElement1 = driver.findElement(By.xpath("//a[normalize-space()='iPhone']/parent::*"));
		
		String parentNodeName1 = parentNodeElement1.getTagName();
		System.out.println("Parent of selfNode " + selfNodeName + ": " + parentNodeName1 );
		
//		another way to find parent node but this comes under normal xpath and not in xpath axes:
		
		WebElement parentNodeElement2 = driver.findElement(By.xpath("//a[normalize-space()='iPhone']/.."));
//		here we used /.. which is a shortcut to get parent node element
		
		String parentNodeName2 = parentNodeElement2.getTagName();
		System.out.println("Parent of selfNode " + selfNodeName + ": " + parentNodeName2 );
		
//=====================================================================================================================
		
//		3: ancestor::
		
		 List<WebElement> ancestorsElements = driver.findElements(By.xpath("//a[normalize-space()='iPhone']/ancestor::*"));
		 
		 System.out.println("Total ancestors of element/tag " + selfNodeName + ":" + ancestorsElements.size());
		
//=====================================================================================================================
		
//		4: child::
		
		WebElement selfnode1 = driver.findElement(By.xpath("//div[@id='search']"));
		
		List<WebElement> childNodes = driver.findElements(By.xpath("//div[@id='search']/child::*"));
		
		System.out.println("Total child elements present under tag '" + selfnode1.getTagName() + "': " + childNodes.size());
		
//=====================================================================================================================
		
//		5: descendants::
		
		WebElement selfNode2 = driver.findElement(By.xpath("//ul[@class='nav navbar-nav']"));
		
		List<WebElement> descendantsNodes = driver.findElements(By.xpath("//ul[@class='nav navbar-nav']/descendant::*"));
		
		System.out.println("Descendants of node " + selfNode2.getTagName() + ": " + descendantsNodes.size());
		
//=====================================================================================================================	
		
//		6: following-sibling::
		
		WebElement selfNode3 = driver.findElement(By.xpath("//a[normalize-space()='Components']"));
		
		List<WebElement> followingSiblings = driver.findElements(By.xpath("//a[normalize-space()='Components']/following-sibling::*"));
		
		System.out.println("Following Siblings of node " + selfNode3.getTagName() + ":" + followingSiblings.size());
		
//=====================================================================================================================
		
//		7:preceding-sibling::
		WebElement selfNode4 = driver.findElement(By.xpath("//body[1]/div[1]/nav[1]/div[2]/ul[1]/li[8]/div[1]"));
		
		List<WebElement> precedingSibling =  driver.findElements(By.xpath("//body[1]/div[1]/nav[1]/div[2]/ul[1]/li[8]/div[1]/preceding-sibling::*"));
		
		System.out.println("Preceding Siblings of node " + selfNode4.getTagName() + ":" + precedingSibling.size());
		
//=====================================================================================================================
	}

}
