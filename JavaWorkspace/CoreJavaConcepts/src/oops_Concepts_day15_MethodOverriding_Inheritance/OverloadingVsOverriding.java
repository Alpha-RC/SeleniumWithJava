package oops_Concepts_day15_MethodOverriding_Inheritance;

//Parent Class:
class ABC
{
	
//	2 normal method:
	
	void m1(int a)
	{
		System.out.println(a);
	}
	
	void m2(int b)
	{
		System.out.println(b);
	}
}


//Child Class:
class XYZ extends ABC
{
	
//	Overriding m1 method from class ABC:
	
	void m1(int a) //Overriding concept, taking same method as in parent class i.e. ABC and changing implementation 
	{  
		System.out.println(a*a);
	}

//	Overriding m2 method from class ABC:
	
	void m2(int b) //Overriding concept, taking same method as in parent class i.e. ABC and changing implementation
	{
		System.out.println(b*b);
	}
	
	void m2(int a, int b) //Overloading method of above m2 method
	{
		System.out.println(a+b);
	}
}

public class OverloadingVsOverriding 
{
	public static void main(String[] args) 
	{
		XYZ xyzobj = new XYZ();
		
		xyzobj.m1(19);
		xyzobj.m2(3);
		xyzobj.m2(20, 10);
	}
}
