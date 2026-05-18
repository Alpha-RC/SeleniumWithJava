package oops_Concepts_day15_MethodOverriding_Inheritance;

public class TestSuperforAnimalClass {

	public static void main(String[] args) 
	{
		Dog d= new Dog(); 
//		Here after creating object for class dog, constructor will get invoked 
//		but as this Dog class is extending class Animal then Constructor of class Animal will also get invoked
		
//		d.DisplayColor();
//		d.eat();
		
		Dog d1 = new Dog("Elephant");
	}

}
