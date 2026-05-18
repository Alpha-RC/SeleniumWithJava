package oops_Concepts_day12_Polymorphism;

public class CallbyReference {

	public static void main(String[] args) {
		
		Test test = new Test();
		
		test.number=200;
//		Here we are declaring the value of Test class variable called number
//		now scope of this variable is limited to its object only i.e. 'test'
		
		System.out.println("value before passing to method: " + test.number);

//		Call method by reference:
		test.m2(test);
//		Here we have sent a whole object to a method m2, so when the variables or methods of this 
//		object will be accessed and if any operations are performed over this variables and methods 
//		then value of these variable and methods will be changed

//		Printing the value of the variable after sending it to method
		System.out.println("Value after method calling: " + test.number);
		
//		Below method will print the variable value
		Test t1 = new Test();
		t1.printVariableValue();
		
	}

}
