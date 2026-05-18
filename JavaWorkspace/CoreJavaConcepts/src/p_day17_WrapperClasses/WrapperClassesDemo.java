package p_day17_WrapperClasses;

public class WrapperClassesDemo {

	public static void main(String[] args)
	{	
//		Primitive data type variables:
		int i = 10;
		double d = 10.5;
		char c = 'A';
		boolean b = true; 
		
//		Converting primitive data type variables into object type variables - called as Auto boxing concept
		Integer    iobj = i; // here iobj is a object type of variable
		Double     dobj = d;
		Character  cobj = c;
		Boolean    bobj = b;
//		Here iobj,dobj,cobj & bobj are object variables of respective wrapper class

		System.out.println(iobj);
		System.out.println(dobj);
		System.out.println(cobj);
		System.out.println(bobj);

//		Converting Variables from Object type to primitive data types - un-boxing concept
		
		int intValue = iobj;
		double doubleValue = dobj;
		char charValue = cobj;
		boolean booleanValue = bobj;
		
		System.out.println(intValue);
		System.out.println(doubleValue);
		System.out.println(charValue);
		System.out.println(booleanValue);
		
		int x = 100;
//		x.  //Here we are getting nothing cause it just a variable which only holds integer value
		
//		but if we create a Integer object 
		Integer y=100;
		Integer z=200;
//		then we can access methods from wrapper class Integer
		System.out.println(y.toString()+z.toString()); //this will not change the original value of y and z objects
	
		
	}

}
