package day7_Arrays;

import java.util.Scanner;

public class LinearSearchInArray {

	public static void main(String[] args) {
	
//____________________________________________________________________________________________________________		

		int a[] = {5,7,9,3,2};
		System.out.print("Enter the number you want to find in array:");
		
		Scanner sc = new Scanner(System.in);
		int search_num = sc.nextInt();
		
		boolean status= false;
		
		System.out.println();						
		System.out.println("Normal for loop result:");
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==search_num) 
			{
				System.out.println(a[i]+ " Number is present at position:"+ i);
				
				status = true;
//				Here we are using status variable as a flag or a check
//				so when we find value in array then we can make its value true and then can break the loop as
//				it don't need any further search
				break;
				
			}
		}
//		If value not found in array that means value of the boolean variable status will remain false and 
//		accordingly we can use if statement to print that value not found in Array like below:
		if(status==false) 
		{
			System.out.println("Number not found in array");
		}
//____________________________________________________________________________________________________________
		
		System.out.println();
		System.out.println("Advanced for loop result:");
		//using advanced for loop 
		
		for(int x:a) 
		{
			if(x==search_num) 
			{
				System.out.println("Element found"); 
				//we can't find the position cause indexing is not supported in for each loop
				status= true;
				break;
				
			}
		}
		if(status==false) 
		{
			System.out.println("Number not found in array");
		}
		
//____________________________________________________________________________________________________________
	
	}

}
