package day9_StringMethods;

import java.util.Arrays;

public class StringReverse {
	
	public static void main(String args[]) 
	{
//_________________________________________________________________________________________________________________________________________________		
		
//		Method 1 - solving by logic - using length() and charAt() methods
		
		System.out.println("Reversing String using existing methods and logic");
		
		String s= "selenium";
		
		System.out.print("Reverse of "+ s + " is: ");
		
		for(int i=s.length()-1; i>=0; i--)
		{
			System.out.print(s.charAt(i));
		}
		System.out.println();
		
		System.out.println("-------------------------------------------------------------------------");

//_________________________________________________________________________________________________________________________________________________

//		Method 2 -By converting string to char array
		
		System.out.println("11. toCharArray() method");

		System.out.println("Reversing string using toCharArray method");
		
		String str = "Welcome";
		char a[]= str.toCharArray(); //This will convert string to char type of Array
		
		System.out.println("Original Array: " + (Arrays.toString(a)));
		
		System.out.print("Reverse of "+str+" is:");
		
		for(int i=a.length-1;i>=0;i--)
		{
			System.out.print(a[i]);
		}
		System.out.println();
		System.out.println("-------------------------------------------------------------------------");
//_________________________________________________________________________________________________________________________________________________

//		Method 3 - Using StringBuffer
		System.out.println("12. StringBuffer Class method");
		System.out.println("Reversing String using StringBuffer object");
		
		StringBuffer str1 = new StringBuffer("Welcome"); // Creating a StringBuffer class variable
		System.out.println("After reversing "+ str1 + ": "+str1.reverse());
		
		System.out.println("-------------------------------------------------------------------------");
		
//_________________________________________________________________________________________________________________________________________________

//		method 4 - Using StringBuilder
		System.out.println("13. StringBuilder class method");
		StringBuilder str2 = new StringBuilder("Welcome");
		System.out.println(str2.reverse());
		
		System.out.println("-------------------------------------------------------------------------");
//_________________________________________________________________________________________________________________________________________________		
	}

}
