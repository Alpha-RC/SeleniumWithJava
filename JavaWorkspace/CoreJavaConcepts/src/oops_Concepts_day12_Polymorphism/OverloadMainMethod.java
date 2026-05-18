package oops_Concepts_day12_Polymorphism;

public class OverloadMainMethod {

//	Overloading main method
	
//	1st method - here we are declaring main method but it is taking some parameter upon calling so 
//	this method is totally different from main method which got execute first upon running class file
	
	void main(int a) 
	{
		System.out.println(a);
	}

//	2nd method - here also it is taking 2 parameters upon calling so this is diff methods
//	just only name is same we call it polymorphism or method overloading
	void main(int a,int b) 
	{
		System.out.println("Sum:"+ (a+b));
	}
	
//	3rd method this is main method which will execute first 
	public static void main(String[] args)
	{
		OverloadMainMethod ov = new OverloadMainMethod(); //creating object of a class
		
		ov.main(1);
		ov.main(10, 10);
	}
	
}
