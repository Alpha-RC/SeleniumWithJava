package p_day17_WrapperClasses.pack1;

public class Test2 {
	
	public static void main(String args[]) 
	{
//			trying to access default variables and methods in another class of same pkg
//			we need to create object of another class in order to access those default var and methods
			Test1 t = new Test1();
			
			System.out.println(t.x);
			t.m1();
			
//			trying to access private variables and methods outside class
//			can't access
			t.y; 
			t.m2;
	}
}
