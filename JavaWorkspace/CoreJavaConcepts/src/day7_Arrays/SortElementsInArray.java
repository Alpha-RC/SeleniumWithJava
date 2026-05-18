package day7_Arrays;

import java.util.Arrays;

public class SortElementsInArray {

	public static void main(String[] args) {
		
//		Sorting Numbers in array
		int a[]= {100,300,200,700,500};
		
//		we cannot directly print the array, either we can use for loop or use built in functions from Arrays
//		class to print it as a  string i.e. Arrays.toSting(Array variable name);
		System.out.println("Before Sorting:"+ Arrays.toString(a));
		
//		to sort the array we can use sort method from class Arrays i.e. Arrays.sort(Array variable name).
//		Note:  this method will just sort the array it will not return the sorted array in any form
		Arrays.sort(a);
		
//		After sorting we can again print the values of that sorted array using Arrays.toString() method:
		System.out.println("After sorting: "+ Arrays.toString(a));
		
//		Sorting Strings
		String s[] = {"A","C","B","E","D"};

		System.out.println("Before Sorting:"+ Arrays.toString(s));
		
		Arrays.sort(s); //This will sort the array
		
		System.out.println("After sorting: "+ Arrays.toString(s));
		
//____________________________________________________________________________________________________________
		
		System.out.println("Assignment1: Sorting array using normal loop:");
		
		int arr[]= {1,3,2,5,4};
		
		System.out.println("Before Sorting: "+ Arrays.toString(arr));
		
		int n = arr.length;
		
		for (int i = 0; i < n-1; i++)
		{
			for (int j = i+1; j < n; j++)
			{
				if( arr[i] > arr[j] )
				{
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		
		
		for (int i = 0; i <= n-2; i++)
		{
			for (int j = i+1; j <= n-1; j++) 
			{
				if( arr[i] > arr[j] )
				{
					int temp = arr[i];
					arr[i]=arr[j];
					arr[j] = temp;
				}
			}
		}
		
//		Printing of array using for loop:
		
		for (int i = 0; i < n; i++) 
		{
			System.out.print(arr[i]+" ");
		}
		
		System.out.println();
//		Printing of array using built in method from class Arrays
		System.out.println("After sorting: " + Arrays.toString(arr));
		
		
	}

}
