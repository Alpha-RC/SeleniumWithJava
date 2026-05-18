package oops_Concepts_day14_Inheritance;

//**********************************
// Parent Class:

class Parent
{  
	void display(int a) 
	{
		System.out.println(a);
	}
}

//**********************************
//			|	   \     
//			|		\
//			|		 \
/*			|		  \							    Creating first child Class for Parent Class as Child1*/
/*			|		   \					   */	class Child1 extends Parent
/*			|			\					   */		{ 
/*			|   		 \	Child Class 1	   */
/*			|  			  \_ _ _ _ _ _ _ _ _\  */		void show(int b) 
/*			|							    /  */		{
/*			|								   */			System.out.println(b);
/*			|								   */		}
/*			V								   */	}
/*     Child Class 2                           */

//Creating second child Class for Parent Class as Child2

class Child2 extends Parent{
	
	void print(int c) 
	{
		System.out.println(c);
	}
}



public class HierarchyInheritance 
{
	public static void main(String[] args) 
	{
		
		Child1 ch1 = new Child1(); //Creating object of class Child1
		
		ch1.display(1);
		ch1.show(11);
		
		Child2 ch2 = new Child2(); //Creating object of class Child2
		ch2.display(111);
		ch2.print(1111);
		ch2.print(11111);
	}

}
