package oops_Concepts_day14_Inheritance;

class ABC
{
	
	//No methods or variables declared for this class
	
}

class XYZ
{
	//No methods or variables declared for this class
}

public class MultipleInheritance {	
	
	public static void main(String[] args) {
		
		ABC obj1 = new ABC();
		
		obj1.equals(obj1); //this equals method is coming from class Object
		
		XYZ obj2 = new XYZ();
		
		obj2.getClass();  // This getClass method is also coming from class Object

/*
		So this means that ABC and XYZ classes extend one common class i.e. class Object.
		
		So basically even if there are no methods or variables in class ABC & XYZ
		there are methods available from Object class for obj1 and obj2 to access 
		
		Cause in java all classes by default extends class "Object".
		
		there is no extend keyword used for each class but it will extends Object class and this is
		default property of every class in java

		So in case of multiple inheritance we cannot inherit classes
		As, the actual concept of inheritance is to extend the parent class and access its variables 
		and methods
		&
		the concept of multiple inheritance is that once class (child class) is extending multiple parent 
		classes (in this cases suppose parent classes are ABC & XYZ)
		
		so here there will be ambiguity as each class is extending Object class that means the parent 
		classes which are being extend will have same methods
		
		Now as in multiple inheritance child class is extending or accessing the methods of parent class
		then object of the child class will not be able to distinguish between the methods which are
		coming from class Object for parent classes

		Like from exactly which class these methods are coming, 
		
		see below e.g for better understanding
		
		There is one class called "Child" and there are 2 other classed which are called 
		Parent1 & Parent2
		
		lets suppose child class extending both Parent1 & Parent2 classes
		
		Class Parent1{
		
		}
		
		Class Parent2{
		
		}
		
		
		Note: there is no syntax like below where child class extend both Parent1 and Parent2 class
		Just for understanding purpose we are written like this
		
		Class Child extends Parent1 and Parent 2
		{
 			now if we create object of this Child class here
 			
 			 Child ch = new Child();
 			 
 			 and try to access one of the method from Parent1 and Parent2
 			 
 			 ch.getClass(); then here there will be ambiguity cause object ch is not able to recognize or 
 			 confused from which class the getClass method is coming
 			 
 			 so this is the reason multiple inheritance is not possible using classed
 			 but with the help of interface we can achieve Multiple Inheritance
		}
		
*/	
	}

}
