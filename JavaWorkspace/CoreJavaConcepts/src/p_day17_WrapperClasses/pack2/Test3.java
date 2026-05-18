package p_day17_WrapperClasses.pack2;

import p_day17_WrapperClasses.pack1.Test1;

public class Test3{

	public static void main(String[] args) 
	{	
		Test1 t = new Test1();
//		we will not be able to access default variables and methods from class Test1 which is in pkg pack1 
		System.out.println(t.x);
		t.m1();		
	}
	
}

