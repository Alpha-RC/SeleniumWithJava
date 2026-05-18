package oops_Concepts_day12_Polymorphism;

public class CallbyValue {

	public static void main(String[] args) {
		
		Test t  = new Test(); 
		//Object reference variable 't' to a class Test
//		t.number =100; 
		//this number variable is of class Test which we can access with the object reference variable
		int number = 100; 
		
		System.out.println("Original value of number variable before calling 'add1toInteger' method: "+ number);
		//--> Calling one method of class Test (i.e. 'add1toInteger') using reference variable i.e. 't'.
		
		//Call method by value
		t.add1toInteger(number); // --> here we are calling add1toInteger method and sending a 
//							            int value number so this is called calling method by value 
		System.out.println("Value of a number variable after calling add1toInteger method: " + number);
		
		System.out.println("___________________________________________________________________________________");
		System.out.println("Note: while calling add1toInteger method in this class,");
		System.out.println("it stores the value of number varaibale in a local variable and");
		System.out.println("then increse that local variabe value by 1");
		System.out.println("not the value of a original variable passed in add1toInteger method");
		System.out.println("So thats why value of a variable number stays same after calling add1toInteger");
				              
		
		
	}

}
