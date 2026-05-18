package day7_Arrays;

import java.util.Arrays;

public class Reverse_array {

	public static void main(String[] args) {
		
	   int a[]= {1,2,3,4,5};
	   
	   for(int i=4;i>=0;i--) 
	   {
		   System.out.print(a[i]+" ");
	   }
	   
	   System.out.println();
	   
	   int i = a.length-1;
	   while (i>=0) 
	   {
		   System.out.print(a[i]+" ");
		   i--;
	   }
	}

}
