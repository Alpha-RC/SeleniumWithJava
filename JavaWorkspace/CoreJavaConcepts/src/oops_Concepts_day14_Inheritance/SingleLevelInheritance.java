package oops_Concepts_day14_Inheritance;


//__________________________________________________________Parent Class___________________________________________________________________________

	//Parent class
	class A
	{
		int a;
	
		void display() 
		{
			System.out.println(a);
		}
	}
	
//_________________________________________________________________________________________________________________________________________________

//__________________________________________________________Child Class____________________________________________________________________________
	
	// Child Class of Parent class
	
	class B extends A {  //--> here extends keyword is used to access all variables and methods of Parent Class A 
		
		int b;
		
		void show()
		{
			System.out.println(b);
		}
	}
	
//_________________________________________________________________________________________________________________________________________________
	
//__________________________________________________________Main Class_____________________________________________________________________________	
	
	public class SingleLevelInheritance {
	
		public static void main(String[] args)
		{
			
			B bobj = new B();  //--> Here we are creating object of Class B only cause it have access to all
							   //	 variables and methods of Class A, so we can access it through Class B
							   //	 object reference variable.
			
			bobj.a=10; //--> Class A variable being accessed using Class B reference variable
			bobj.b=20;
			
			bobj.display(); //--> Class A method being accessed using Class B reference variable
			bobj.show();
		}
	
	}
