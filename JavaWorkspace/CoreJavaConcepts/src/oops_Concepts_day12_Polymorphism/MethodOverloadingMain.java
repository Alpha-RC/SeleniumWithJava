package oops_Concepts_day12_Polymorphism;

public class MethodOverloadingMain {

	public static void main(String[] args) 
	{
		
		MethodOverloading add = new MethodOverloading();
		
		add.sum();  			 //--> Calling 1st Method 
		add.sum(56.1111, 87.09); //--> Calling 2nd Method
		add.sum(45.34, 13);		 //--> Calling 3rd Method
		add.sum(10, 10.11);		 //--> Calling 4th Method
		add.sum(1, 5);			 //--> Calling 5th Method
	}

}
