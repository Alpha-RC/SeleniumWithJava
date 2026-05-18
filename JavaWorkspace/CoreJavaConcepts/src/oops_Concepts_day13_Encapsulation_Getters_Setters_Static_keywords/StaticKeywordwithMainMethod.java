package oops_Concepts_day13_Encapsulation_Getters_Setters_Static_keywords;

public class StaticKeywordwithMainMethod {

	//static variable
	static int a=10;
	
	//non-static variable
	int b=20;
	
	//Static method
	static void m1()
	{
		System.out.println("This is m1 method which is a static method...");
	}
	
	//non-static method
	void m2()
	{
		System.out.println("This is m2 which is non-static method");
	}
	
//	non-static method:
	void m3()
	{
		System.out.println(a);
		System.out.println(b);
		m1();
		m2();	
	}
	
//	Overloaded main method with static access modifier: means overloaded main as static method
	static void main() 
	{
		System.out.println("This is static overloaded method of main method");
	}
	
	public static void main(String[] args)
	{
		//We can access static variables and static methods directly from a static method without creating object
		System.out.println(a);
		m1();
		main();
		
		
//		Trying to access non-static variables and non-static methods directly in a static method
//		System.out.println(b);
//		m2();
		
//		We cannot access class variable b and class method m2 cause they are not static
//		& from this static main method we can only access static variables and static methods directly without an
//		object, So to access these variables and methods we need to create an object of class 
//		StaticKeywordwithMainMethod to access these variables and methods
		
		StaticKeywordwithMainMethod sk = new StaticKeywordwithMainMethod();
		
		System.out.println(sk.b);
		sk.m2();
		sk.m3();
		
		System.out.println();
		
		System.out.println("Note: Static methods can access static variables and Static Methods without creating any object of a class");
		System.out.println("      Static methods can access non-static variables and methods by creating object reference variable of class");
		System.out.println("      Non-Static methods can access static and non-static variables and methods directly without creating any object reference variable of class");
	}	
}
