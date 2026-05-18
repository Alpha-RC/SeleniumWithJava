package oops_Concepts_day16_InterfaceAndAbstractClass;

interface Shape
{
	int length = 10; // in interface this variable is by default final and static, 
	                 // we don't have to mention these access modifiers to the variables in interface
					 // and as variables are static and final we need to assign the value to the variable.
						
	int width =20; //final and static
	
/*
  	Now interface allow 3 types of methods
  		1. Abstract method
		2. default method
		3. static method
*/
	
	
//	1. Abstract Method:
	void circle(); // this is called a abstract method where there is no implementation/body,
				   // just declaration and by default these abstract methods are public in interface.


//	if we try to create normal method like below then we will face error
/*
	void m1()
	{
		System.out.println("This is normal method in Interface which will not execute as it is not allowed");
	}
*/
	
//	2. default Method
	
//	we can create default method like below and this method can be implemented in interface:
	default void square()
	{ 
		System.out.println("This is default square method in interface 'Shape'");
	}
	
	
//	3. static method:
	
//	we can also create static method like below and implement it:
	static void rectangle() 
	{
		System.out.println("This is static rectangle method in interface 'Shape'");
	}

}


public class InterfaceDemo implements Shape 
{
//	Here we are implementing the abstract method from Interface 'Shape', this is like overriding the method:
	
//	While accessing the abstract method from interface we need to specify public as access modifier 
//	cause in interface all methods are by default 'public' expect default
//  and in a class all normal methods are by default of type 'default'
//	So when we created this method in class its visibility of access level got reduced 
//	so we need to equal it with the interface access modifier which is public
	
	public void circle() 
	{ 
		System.out.println("This is circle from interface 'shape'");
	}
	
	
//	This is own method of class InterfaceDemo
	void triangle() 
	{
		System.out.println("This is triagle method from class 'InterfaceDemo'");
	}	
	
	public static void main(String[] args) 
	{
			
//		Scenario 1: Creating object reference variable for class InterfaceDemo
		InterfaceDemo idobj = new InterfaceDemo();
		
		idobj.circle(); // Here circle is an Abstract method from interface Shape which got implemented in
//					       class InterfaceDemo
		
		idobj.square(); // Here square is a default method in interface Shape which is already implemented
//						   in interface Shape
		
		Shape.rectangle(); //Here rectangle is a static method in interface Shape so we can access it
//							 directly without an object but as this method is not in class InterfaceDemo
//							 we need to use 'interface name.method name' process to access rectangle method
		
		idobj.triangle(); // This is a default method from class InterfaceDemo so we can access it with
//							 Object reference variable
		
		System.out.println("Length ="+idobj.length); //as created object have access to all the variables
		System.out.println("Widht  ="+idobj.width);  //and methods,we can also access static variables with 
													 //object reference variable but there will be warning
		
		
		System.out.println("Length ="+Shape.length); //As length and width are by default static variables
		System.out.println("Widht  ="+Shape.width);  //we can access it with class name.variable name
		
		System.out.println(Shape.length+Shape.width);
		
		
//		Scenario 2: creating interface Shape variable and storing class InterfaceDemo object in it
		Shape sh = new InterfaceDemo();
					
		sh.circle();
		sh.square();
		//sh.rectangle(); //This static method of interface Shape can only be accessed as Shape.rectangle
		Shape.rectangle();	
		//sh.triangle(); //We can't access class InterfaceDemos methods and variables using interface 
//						 object reference variable cause sh don't contains the method triangle
//						 Here we are able to access abstract methods of interface Shape cause class 
//					     InterfaceDemo implements abstract methods of interface Shape
				
//		1. So in scenario 2 we are giving user a object reference variable of interface Shape 'sh'
//		2. so user can just access variable values and can only call abstract and default methods 
//		   of interface
//		3. if we give user the name of interface which is 'Shape' then user will be able to access final
//		   variables and static methods
//		4. User will not be able to access class InterfaceDemo variables and methods where the actual 
//		   implementation is done.
		
//		Scenario 2 is preferred to achieve data abstraction
		
//		Accessing interface variable and storing them in a normal variable;
		int InterfaceVaribaleStore = Shape.length;
		InterfaceVaribaleStore = Shape.width;
		
	}

}
