package day4_conditionalStatements;

public class If_else_statement {

	public static void main(String[] args) {
		int personAge = 20;
		
		if(personAge >= 18)
		{
			System.out.println("Person is eligible for voting");
		}
		else
		{
			System.out.println("Person is not eligible for voting");
		}
		
//		even or odd
		int num = 11;
		if(num%2==0) {
			System.out.println(num + " is even number");
		}
		else
		{
			System.out.println(num + " is odd number");
		}
		
		
//		Multiple conditions
		int  number = 0;
		if(number>0)
		{
			System.out.println(number + " is positive number");
		}
		else if(number<0 ) {
			System.out.println(number + " is negative number");
		}
		else {
			System.out.println("Number is zero");
		}
		
//		Largest of 3 numbers
		int a= 10,b=20,c=30;
		
		if(a>b && a>c) 
		{
			System.out.println("a is the largest number");
		}
		else if(b>a && b>c) 
		{
			System.out.println("b is the largest number");
		}
		else 
		{
			System.out.println("c is the largest number");
		}
	}

}
