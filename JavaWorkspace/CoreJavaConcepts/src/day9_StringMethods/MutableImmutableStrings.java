package day9_StringMethods;

import java.util.Arrays;

public class MutableImmutableStrings {

	public static void main(String[] args) {

//_________________________________________________________________________________________________________________________________________________		

//		String - Immutable - Cannot change
		String s  = "Welcome";
		
//		Suppose we want to concat 'to java' to String variable s
		s.concat("To java"); //This will not change the original value of string s, but it will return a string where it will concat the value
				
//		So after printing s value it will not change
		System.out.println(s); //Welcome
//_________________________________________________________________________________________________________________________________________________		

//		StringBuffer - mutable - can change

		StringBuffer s1 = new StringBuffer("Welcome");
		s1.append(" To Java"); // this will change the original value of s1 to "Welcome To Java"
		System.out.println(s1); 
//_________________________________________________________________________________________________________________________________________________

//		StringBuilder - mutable - can change
		StringBuilder s2 = new StringBuilder("Welcome");
		s2.append(" To Java"); // this will change the original value of s2 to "Welcome To Java"
		System.out.println(s2); 
//_________________________________________________________________________________________________________________________________________________		
		
//		Checking Mutable concept on Arrays
		int a[]= {6,2,3,5,1};
		int b[]= a;
		
		System.out.println("Printing the values before sorting");
		
		System.out.println("a=" +Arrays.toString(a)); 
		System.out.println("b=" +Arrays.toString(b));
		
		Arrays.sort(a); //mutable - can change the original value 
		
		System.out.println("After sorting only 'a' array ");
		System.out.println("a=" +Arrays.toString(a));
		System.out.println("b=" +Arrays.toString(b));
		
//_________________________________________________________________________________________________________________________________________________
	}

}
