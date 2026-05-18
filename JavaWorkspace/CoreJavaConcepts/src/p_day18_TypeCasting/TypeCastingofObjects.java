package p_day18_TypeCasting;

class Parent{
	
	String parentVariable ="john";
	
	void parentMethod() 
	{
		System.out.println("This is m1 from parent class");
	}
}

class Child extends Parent{
	
	int childVariable = 101;
	
	void childMethod() 
	{
		System.out.println("This is m2 from child class");
	}
}  

public class TypeCastingofObjects {

	public static void main(String[] args) {
		
		//Creating object of a Child class
		Child c = new Child();
		
		//accessing parent variables and methods
		System.out.println(c.parentVariable);
		c.parentMethod();
		
		//accessing child variables and methods
		System.out.println(c.childVariable);
		c.childMethod();
		
		//creating object variable of parent class and storing child object in it
		Parent p = new Child(); //UpCasting
		
		//Accessing parent class variables and method with parent object
		System.out.println(p.parentVariable); // parent
		p.parentMethod();
		
		//Accessing child class variables and methods using parent object
		//System.out.println(p.childVariable); //child variables
		//p.childMethod();//child method
		//We are not able to access child class variables and methods using parent object
		
		
		//DownCasting
		Parent p1 = new Parent();
		//Child c1 = p1; //here we are trying to store larger object into a smaller object
		//So we need to convert p1 object in to a smaller object by typecasting
		Child c1 = (Child) p1;
		System.out.println(c1.parentVariable);
		c1.parentMethod();
		
		System.out.println(c1.childVariable);
		c.childMethod();
		
		
	}

}
