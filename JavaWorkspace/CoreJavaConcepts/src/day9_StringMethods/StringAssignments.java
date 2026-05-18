package day9_StringMethods;

import java.util.Scanner;

public class StringAssignments {

	public static void main(String[] args) {
		/*
		1) Check String is palindrome or not
         String s= "MADAM"
         Output: MADAM is palindrom.
         
         String s="Welcome"
         Output: Welcome is Not palindrom.

         Ref link: https://www.youtube.com/watch?v=8BlUi4-4N4E
		
		*/

//_________________________________________________________________________________________________________________________________________________

//		String s= "MADAM";
		String s= "WELCOME";
		String rev = "";
		
		for(int i=s.length()-1;i>=0;i--) 
		{
			rev = rev + s.charAt(i);
		}
		System.out.println("After reversing string "+s+": "+rev);
		
		
		if(rev.equals(s)) 
		{
			System.out.println("Output: Given string " + s + " is palindrom");
		}
		else 
		{
			System.out.println("Output: Given string " + s + "' is not palindrom");
		}
//_________________________________________________________________________________________________________________________________________________		
		
		/*
		2) Remove Junk or Special Characters in String

		wel&&^^%%*())*come
		output: welcome

		Ref link: https://youtu.be/x0SghWs1bsE
		*/
		
		String s1 = "(*&^%$#$Welcome*&^*to Java123";
		System.out.println(s1.replaceAll("[^a-zA-Z0-9]", ""));
//_________________________________________________________________________________________________________________________________________________

		/*
		3) How To Remove White Spaces in a String

		we l co m e
		output: welcome

		Ref link: https://youtu.be/-Miz0uInWVw
	    */
		
		String s2 = "we l co m e";
		System.out.println(s2.replace(" ", ""));
//_________________________________________________________________________________________________________________________________________________

		/*
		4) Count Occurrences of a Character in a String
		Ref link: https://youtu.be/jbGxTi0bi7c
		*/
		
		String s4= "Welcome";
		char a = 'e';
				
		int count=0;
		char c[] = s4.toCharArray();
		
		for(int i=c.length-1;i>=0;i--) 
		{
			if(c[i]==a) 
			{
				count++;
			}
		}
		
		System.out.println("Count of Character " + a + " in string "+ s4 +": "+ count);
//_________________________________________________________________________________________________________________________________________________
		
		/*
		5) Count Words in a String
		Ref link: https://youtu.be/dTWfNdfpr_g
		*/
		
		String s5 = "Welcome to Java Selenium";
		
		String str[] = s5.split(" ");
		int count1=0;
		
		for(int cnt=str.length-1;cnt>=0;cnt--)
		{
			count1++;
		}
		System.out.println("Total words in given strings are:" + count1);
		
//_________________________________________________________________________________________________________________________________________________
	}
}
