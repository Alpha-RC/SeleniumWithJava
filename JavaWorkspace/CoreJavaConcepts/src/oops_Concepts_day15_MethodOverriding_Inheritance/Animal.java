package oops_Concepts_day15_MethodOverriding_Inheritance;

//_________________________________________________________________________________________________________________________________________________

public class Animal 
{
	String color = "White";
	
	void DisplayColor() 
	{
		System.out.println(color);
	}
	
	void eat() 
	{
		System.out.println("Eating.....");
	}
	
//	Default constructor
	Animal() 
	{ 
		System.out.println("This is Animal class default constructor");
	}

//	overloaded Parameterized constructor 
	Animal(String name) 
	{
		System.out.println(name);
	}
}

//_________________________________________________________________________________________________________________________________________________


class Dog extends Animal
{
//	Overriding Variable 'color' of parent class Animal
	String color = "Black"; 
	
//	Overriding method 'DisplayColor' of parent class Animal:
	void DisplayColor()  
	{
		System.out.println(super.color); // Here we used super keyword is pointing/referencing parent class of class Dog
										 // which will invoke Parent class variable 'color' 
										 // So now instead of Black it will print White upon calling
	}
	
//	Here also eat method of class Animal got override
	void eat() 
	{ 
		System.out.println("Eating bread"); // changing implementation of method eat
		super.eat(); //This will call eat method of parent class 'Animal'
	}
	
//	Default Constructor
	Dog()
	{
		super();//This will invoke parent class constructor, but here super keyword is optional any way it will 
//				  invoke parent class constructor.
		
//		System.out.println("This is Dog..");
	}
	
//	Parameterized constructor
	Dog(String name)
	{
		super(name); //Now here as Dog class extends parent class 'Animal' it has access to its parent classes all 
//					   variables, methods and constructor, so when we create object of class Dog for parameterized 
//					   constructor then it will invoke Dog class parameterized constructor
//					   but here we have called super(name) keyword with parameter so it will invoke parent class
//					   parameterized constructor 
	}
	
	
	
	
//	If we try to override the constructor of parent class in child class
//	then it will considered as a normal method for this child class
	
//	for e.g. if we override Animal constructor like below then java gives error: "Return type for the method is missing"
//	So basically it is not considering below method as constructor but as a normal methods which needs a return type	
	
	Animal() 
	{ 
		System.out.println("This is Animal class default constructor");
	}
}
