package oops_Concepts_day12_Polymorphism;

public class ConstructorOverloading {
	
	double width, height,depth;
	
//	1st constructor - this is default constructor
	ConstructorOverloading() 
	{
//		width = 0;
//		height = 0; 
//		depth = 0;
		width=height=depth=0;
	}
	
//	2nd constructor - this is parameterized constructor
	ConstructorOverloading(double  w,double h,double d)
	{
		width = w;
		height = h; 
		depth = d;
	}
	
//	3rd constructor - this is also parameterized constructor
	ConstructorOverloading(double len)
	{
		width = height = depth = len;
	}
	
//  method to calculate volume
	 double volume() 
	{
		return (width*height*depth);
	}
}
