package oops_Concepts_day12_Polymorphism;

public class MethodOverloading {
	
	int a=10 ,b=20;
	
	//1st Method
	void sum()
	{
		System.out.println(a+b);
	}
	
	//2nd Method
	void sum(int x,int y)
	{
		System.out.println(x+y);
	}
	
	//3rd Method
	void sum(double x,double y)
	{
		System.out.println(x+y);
	}
	
	//4th Method
	void sum(int x,double y)
	{
		System.out.println(x+y);
	}
	
	//5th Method
	void sum(double y,int x)
	{
		System.out.println(x+y);
	}
}
