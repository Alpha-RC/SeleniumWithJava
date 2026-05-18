package oops_Concepts_day11_JavaMethods_and_Constructors;

public class ConstructorDemo 
{
	//class variables/instances:
	int x,y;
	
	//Default Constructor
	public ConstructorDemo()   
	{
		x=10;
		y=20;
	}
	
	//Parameterized constructor
	public ConstructorDemo(int a,int b)   
	{
		x=a;
		y=b;
	}
	
	void sum() 
	{
		System.out.println(x+y);
	}

}