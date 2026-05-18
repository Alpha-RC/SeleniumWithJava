package oops_Concepts_day12_Polymorphism;

public class Test {

//	1. Method for callByValue:
	
//________________________________________________________________________________________________________________	

//	In below method number is a local variable (scope of that variable is valid for that method only) 
//	which can only be used in method add1toInteger.
	
	void add1toInteger(int number) 
	{
//		number = number+1;  //--> here number variable is a local variable
//		number+=1;
//		number++;
		++number;
		
		System.out.println("While calling add1toInteger method the value is:" + number);
	}
	
//________________________________________________________________________________________________________________	
	
//	2. Method for callByReference:

//________________________________________________________________________________________________________________
	
	int number;
//	This is a class variable and not a global variable
//  Global variable are created outside of class but in java there is no 
//	concept of global variable so we can't declare variable outside class
 
	void m2(Test t)
	{
		t.number=t.number+10;
		System.out.println("Value in the method: "+ t.number);
	}
	
//	Below method is accessing the variable of this class
//	Through object t1 which is created in class CallbyReference
//	this means if any variable is declared in class level then that
//	variable can be accessed only through an object of the class to
//	assign dynamic value to that variable.
	
//	even to print the value like below we need one method
//	without method we cannot print value in class
	void printVariableValue()
	{
		System.out.println(number);
	}


//________________________________________________________________________________________________________________
}
