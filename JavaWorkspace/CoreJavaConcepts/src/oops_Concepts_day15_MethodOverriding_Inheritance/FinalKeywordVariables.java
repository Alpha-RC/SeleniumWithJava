package oops_Concepts_day15_MethodOverriding_Inheritance;

class Test
{
	int x=100;
	final int y=200; // Value of this variable is constant as it is a final variable
}


public class FinalKeywordVariables {

	public static void main(String[] args) 
	{	
		Test t = new Test();
		t.x =200;  //Here we can change the value of a x with object creation of class Test
		System.out.println("x="+t.x);
		
		t.y =300;  //Here we are accessing y variable from class Test using object reference variable
				   //but in class Test y variable in final variable means its value is constant and can't be changed
					
		System.out.println("y="+t.y); // So here we will get final value printed
	}

}
