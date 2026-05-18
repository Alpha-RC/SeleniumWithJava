package p_day18_TypeCasting;

class Animal{}  //Parent class of child classes Dog and Cat

class Dog extends Animal{} //child class of Animal class
class Cat extends Animal{} //child class of Animal class

public class TypeCastingObjectsRules {

	public static void main(String[] args) 
	{	
		Animal an1 = new Animal();

		//DownCasting rules for objects	
		//Rule 1: Conversion is valid or not
		
			Animal an2 = new Dog();
			
			Cat ct1= (Cat) an2;
//       	|    |     |    |
//		 	V    V     V    V		
//       	A    b     C    d  --> Capital are representing classes and smaller ones are representing object variables
		
//		Now the rule - the type of 'd' and 'C' must have some relationship (either parent to child or child to parent)
//		So in above scenario Cat is child class of Animal and an2 is a object of Animal
//		So Rule 1 is valid based on above condition
		
			Dog dg1 = new Dog();
			Cat ct2 = (Cat) dg1; //So this is not valid for conversation because there is no relation between 'd' and 'C'
			//So above expression is not valid as per Rule 1
		
		//Rule 2: Assignment is valid or not
		//'C' must be either same or child of A
		
			Animal an3 = new Dog();
			Cat ct3 =  (Cat) an3; //Here C can be same as A or it can be child of A, but here A don't have any child
			//So above expression is valid as per rule 2
			
			Animal an4 =  new Dog();
			Cat ct4 = (Dog) an4; //here d and C satisfy the rule 1 but C is not same or child of A
			//So here rule 2 is not satisfied, so this expression is not valid as per Rule 2
		
		//Rule 3: 
		//The underlying object type of 'd' must be either same or child of 'C' 
			
			Animal an5 = new Dog();
			Cat ct5 = (Cat) an5; //Here 'd' objects type is Dog and that is not same or child of C
			//Means here an5 is a object type of Dog and Dog is neither same to a typeCasting expression i.e. (Cat) nor a child of (Cat)
			//So as per rule 3 this is invalid expression
			
		//Rule 1 Rule 2 and Rule 3
			Animal an6 = new Dog();
			Dog dg2 = (Dog) an6;
			
			//so for above expression-
			//Relation between 'C' and 'd' is valid as per rule 1, cause an6 is a object variable of class animal which is parent of class Dog
			//So 'C' is a child of 'd'
			
			// Relation between A and C is valid as per rule 2, cause both are same class i.e. Dog
			//So 'C' is same of 'A'
			
			//Relation between object type of 'd' and 'C' is valid as per rule 3,cause both are of same class Dog.
			//So object type of 'd' is same as class 'C'
			
			//So above expression is valid and we will not face any run time exceptions			
	}

}
