package oops_Concepts_day15_MethodOverriding_Inheritance;

class Test1
{	
	void m1() 
	{
		System.out.println("This is m1 method from Test1 class ");
	}
	
	final void m2() 
	{
		System.out.println("This is m2 method from Test1 class ");
	}
		
}

class Test2 extends Test1
{
//	Overriding m1 method from parent class Test1
	void m1() 
	{
		System.out.println("This is m1 method from Test2 class");
	}
	
//	Overriding final m2 method from Test1 class
	void m2()  //Here we cannot override this method from parent class cause this is final method in parent class 
	{
		System.out.println("This is m2 method from Test1 class ");
	}
}

public class FinalKeywordMethods 
{
	public static void main(String[] args) 
	{
	
	}
}
