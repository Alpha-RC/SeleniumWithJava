package p_day17_WrapperClasses.pack2;

import p_day17_WrapperClasses.pack1.Test1;

public class Test4 extends Test1{

	public static void main(String[] args) 
	{
		Test4 t = new Test4();
//		Accessing protected variables and methods using inheritance
		System.out.println(t.z);
		t.m3();
	}

}
