package day7_Arrays;

import java.util.Scanner; //to use scanner class we need to import scanner utilities like this

public class ScannerClass {

	public static void main(String[] args) {
		
//		int a=1; //hard coded value
//		System.out.println(a);

//		How to take input from keyboard/at run time
		Scanner sc = new Scanner(System.in);
		
//		Taking Integer value from user:
		
		System.out.print("Enter a number:");
		int a= sc.nextInt();
		System.out.println("The value you entered is "+a);
		System.out.println();
		
//		floating Number
		System.out.print("Enter a floating number number:");
		float float_num = sc.nextFloat();
		System.out.println("Given floating number is "+ float_num);
		System.out.println();
		
//		Decimal number
		System.out.print("Enter a decimal number");
		double decimal= sc.nextDouble();
		System.out.println("Given decimal number is "+ decimal);
		System.out.println();
		
//		String
		System.out.print("Please enter your name: ");
		String name = sc.next();
		System.out.println("Your name is "+ name);
		
//		Taking multiple input from scanner
		Scanner readMultiple = new Scanner(System.in);
		System.out.println("Enter First number");
		int num1 = readMultiple.nextInt();
		
		System.out.println("Enter Secnd number");
		int num2 = readMultiple.nextInt();
		
		System.out.println("Sum of 2 numbers: "+(num1+num2));
		
	}

}
