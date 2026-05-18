package day7_Arrays;


import java.util.Arrays;

public class ObjectTypeArray {

	public static void main(String[] args) 
	{
		Object a[] = new Object[5];
		
		a[0] = 100;
		a[1] = "Welcome";
		a[2] = 'A';
		a[3] = true;
		a[4] = 10.5;
		
		System.out.println(Arrays.toString(a));
		System.out.println();
		
		for(Object x:a) 
		{
			System.out.print(x+" ");
		}
		
		System.out.println();
		
		for (int i=0;i<a.length;i++) 
		{
			System.out.print(a[i]+" ");
		}
		
	}

}
