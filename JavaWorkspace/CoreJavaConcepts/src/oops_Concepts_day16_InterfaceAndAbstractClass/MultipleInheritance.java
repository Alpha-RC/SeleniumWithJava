package oops_Concepts_day16_InterfaceAndAbstractClass;

public class MultipleInheritance implements I1,I2 {

	public void m1() 
	{
		System.out.println("This is m1 method from interface I1");
	}
	
	public void m2() 
	{
		System.out.println("This is m2 method from interface I2");
	}
	
	public static void main(String[] args) 
	{	
		MultipleInheritance miobj = new MultipleInheritance();
		
		miobj.m1();
		miobj.m2();
		
		System.out.println("x="+miobj.x);
		System.out.println("y="+miobj.y);
		
		System.out.println("x="+I1.x);
		System.out.println("y="+I2.y);
	}

}
