package day2_dataTypeVariables;

public class Variables {

	public static void main(String[] args) {
		
		int a; //Declaring the variable
		a=34;  //Assigning value to declared integer
		
		System.out.println("Previous value of a is " + a); //Printing the value 
		
		a=35; //re-assigning value to variable a, this will change the value from 34 to 35
		System.out.println("Now value of a is " + a);
		
//		enter Syso + ctrl + Space for shortcut to System.out.println();
		
		int b = 200; //declaration and Assignment 
		System.out.println("b="+ b);
		b= 400;
		System.out.println("Now value of b is "+ b);
		
		System.out.print(a);
		System.out.print(b);
		
		//Different Numeric Data types:
		
		byte a1 = 120;
		System.out.println("Value of byte variable 'a' is: "+ a1);
		
		short b1 = 250;
		System.out.println("Value for Short variable 'b' is: " + b1);
		
		int c=1234566788, d= 2000987665;
		System.out.println("value of int variable c="+ c +" & "+ "d=" + d);
		
		long l = 1987656787767889977L; //long data type need literal
		System.out.println(l);
		
//		Decimal Numbers
		float price = 125.02f; //Float need Literal
		System.out.println(price);
		
		double item_price = 126.09876776;
		System.out.println(item_price);
		
//		Character data type
		char grade = 'A';
		System.out.println(grade);
		
//		Boolean
		boolean e = true;
		System.out.println(e);
		
//		String - Pre-defined class by Java It comes in  java.lang package
		String name = "Rohit Chillal";
		System.out.println("Hello Friend, My name is " + name);
		
		String s = new String();
	}
 
}
