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

//		1: Self node:
		WebElement selfNodeElement =  driver.findElement(By.xpath("//a[normalize-space()='iPhone']/self::*"));
		
		String selfNodeName = selfNodeElement.getTagName();
		System.out.println("Self Node: " + selfNodeName);

//=====================================================================================================================

//		2: Parent Node:
		WebElement parentNodeElement1 = driver.findElement(By.xpath("//a[normalize-space()='iPhone']/parent::*"));
		
		String parentNodeName1 = parentNodeElement1.getTagName();
		System.out.println("Parent of selfNode " + selfNodeName + ": " + parentNodeName1 );
		
//		another way to find parent node but this comes under noraml xpath and not in xpath axes:
		
		WebElement parentNodeElement2 = driver.findElement(By.xpath("//a[normalize-space()='iPhone']/.."));
//		here we used /.. which is a shortcut to get parent node element
		
		String parentNodeName2 = parentNodeElement2.getTagName();
		System.out.println("Parent of selfNode " + selfNodeName + ": " + parentNodeName2 );
		
//=====================================================================================================================
		
//		3: Child Node:
		
		WebElement selfnode1 = driver.findElement(By.xpath("//div[@id='search']"));
		String selfNodeName1  = selfnode1.getTagName();	
		
		List<WebElement> childNodes = driver.findElements(By.xpath("//div[@id='search']/child::*"));
		
		System.out.println("Total child elements present under tag '" + selfNodeName1 + "': " + childNodes.size());
		
//=====================================================================================================================

	}

}
