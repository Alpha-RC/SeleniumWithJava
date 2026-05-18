package oops_Concepts_day11_JavaMethods_and_Constructors;

public class Greetings {
   
//_________________________________________________________________________________________________________________________________________________
	
//	1) No parameters,  No Return Value method
	
	void m1()  // --> This method is returning nothing thats why we use void and 
//					  also not taking any parameters when being called so added empty () after m1	
	{
		System.out.println("Hello....");
	}
//_________________________________________________________________________________________________________________________________________________	

//	2) No Parameters but returns some value
	
	String m2() // --> This method is returning a String Value but not taking any parameters to perform any 
//					   certain types of operations
	{
//		String str = "Hello how are you?";
//		return str;
		return("Hello how are you?"); //--> To return something from a method/function we need to use keyword 
//											return.
	}
//_________________________________________________________________________________________________________________________________________________
	
//	3) takes parameters and returns nothing
	
	void m3(String name) { //--> This method is of type void so it will not return anything but it is asking 
//							for one String value as name so while calling this methods we need to send name
		System.out.println("Hello "+ name); //--> Here we are concating Hello with value of name variable
	}
//_________________________________________________________________________________________________________________________________________________
	
//	4) takes parameters and return value/(s).
	String m4(String name)
	{
		return("Hello "+name);
	}
//_________________________________________________________________________________________________________________________________________________

}
