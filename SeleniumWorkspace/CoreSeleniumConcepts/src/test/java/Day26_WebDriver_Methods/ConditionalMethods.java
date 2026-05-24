package Day26_WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {
	
	public static void main(String args[]) {
		
//		conditional method are applied on a WebElement and returns only boolean value
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demo.nopcommerce.com/register");
		
//===========================================================================================================================
		
//		1. isDisplayed() method: 
		
//		Returns true if element is displayed and false if element is not displayed on page:
		
		WebElement imgElement = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		System.out.println("Display Status of logo: " + imgElement.isDisplayed());
		
//		Instead of storing the element in WebElement variable we can directly get the conditional value of that
//		element and store it in boolean variable.
		
		boolean isImgDisplayed = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']")).isDisplayed();
		System.out.println("Display Status of logo: " + isImgDisplayed);
		
//		and also we can avoid storing it in boolean variable if we just want to print the display status of logo.
		
		System.out.println("Display Status of logo: " + 
							driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']")).isDisplayed());
		
//		System.out.println();
	
//===========================================================================================================================
		
//		 2. isEnabled() method:
		
//		returns boolean value if any element is enabled or not like below 
		
//		checking if first name field is enabled or not
		boolean isFirstNameEnabled = driver.findElement(By.xpath("//input[@id='FirstName']")).isEnabled();
		System.out.println("\nFirst Name element enabled status: "+isFirstNameEnabled);
		
//===========================================================================================================================
		
//		3. isSelected() method:
		
//		returns if any particular element is selected or not like radio button
		
//		collecting below 2 radio button elements:
		WebElement maleRadioButton = driver.findElement(By.xpath("//input[@id='gender-male']"));
		WebElement femaleRadioButton = driver.findElement(By.xpath("//input[@id='gender-female']"));
		
		
//		printing the status of these elements using isSelected method:
		
		System.out.println("\nBefore selection:");
		
		System.out.println("male radio button status: " + maleRadioButton.isSelected());     //ER: false
		System.out.println("female radio button status: " + femaleRadioButton.isSelected()); //ER: false
		
//		now we are clicking on one of the radio button and get its status if it is selected or not.
		
//		clicking on male radio button:
		maleRadioButton.click();
		
//		checking status of both elements:
		System.out.println("\nAfter selecting male:");
		System.out.println("male radio button selected status: " + maleRadioButton.isSelected());     //ER: true
		System.out.println("female radio button selected status: " + femaleRadioButton.isSelected()); //ER: false
		

//		clicking on female radio button:
		femaleRadioButton.click();
		
//		checking status of both elements:
		System.out.println("\nAfter selecting female:");
		System.out.println("male radio button selected status: " + maleRadioButton.isSelected());     //ER: false
		System.out.println("female radio button selected status: " + femaleRadioButton.isSelected()); //ER: true
		
//===========================================================================================================================
		
	}
}
