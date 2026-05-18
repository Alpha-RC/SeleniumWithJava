package day6_Arrays;

import java.util.Arrays; //to use shortcuts like Arrays.toString({Variale_name_here}) we need to import Array utilities from java like this

public class SingleDimentionalArray {

	public static void main(String[] args) {
		
//		declaration of array variable

//		Approach 1
		int a[]= new int[5];  //Declaration
		
//		Adding values into array
		a[0] = 10; 
		a[1] = 20; 
		a[2] = 30;
		a[3] = 40;
		a[4] = 50;

		
//		Approach 2
//		Declaration + Assignment of values
		int b[]= {1,2,3,4,5}; 
		
		
//		To find size/length of an Array
		System.out.println("Size/length of a array is "+ b.length);
		
//		Read a single value from an array
		System.out.println("Second element in array is "+a[1]);
//														   ^
//														   |
//		                                            here 1 is Index number
//		Read Multiple values in array
		System.out.println(Arrays.toString(b));
//		Arrays.toString() always returns a array as a string
		
		
//		we can get individual values
	
//		Normal for loop
		System.out.print("[");
		
		for(int i=0;i<a.length;i++) 
		{
			System.out.print(b[i]+" ");
		}
		
		System.out.print("]");
		
		
		System.out.println();
		
//		Enhanced for loop / for each loop
		
		for(int x:b) {
			System.out.println(x);
		}
		

	}

}
