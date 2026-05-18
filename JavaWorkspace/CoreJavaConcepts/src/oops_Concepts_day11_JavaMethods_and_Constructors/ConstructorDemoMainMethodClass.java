package oops_Concepts_day11_JavaMethods_and_Constructors;

public class ConstructorDemoMainMethodClass {

	public static void main(String[] args)
	{
//		creating object reference variable for class ConstructorDemo
		ConstructorDemo cnst1 = new ConstructorDemo();
		//--> This will invoke default constructor
		cnst1.sum();
		
		ConstructorDemo cnst2 = new ConstructorDemo(1, 2); 
		//--> this will invoke parameterized constructor
		cnst2.sum();
	}
}