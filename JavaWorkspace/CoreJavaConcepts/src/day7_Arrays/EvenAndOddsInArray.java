package day7_Arrays;

public class EvenAndOddsInArray {

	public static void main(String[] args) {
		
		int a[] = {1,2,3,4,5,6,7,8,9,10,11,12,13} , even=0 , odd =0;
		
		System.out.println("******************using normal for loop******************");
		
		for (int i = 0; i < a.length; i++) 
		{
			if(a[i]%2==0) 
			{
				even++;
			}
			else
			{
				odd++;
			}
		}
		
		System.out.println("Total even number in array a: " + even);
		
		System.out.println("Total odd number in array a: " + odd);
		
		System.out.println();
		System.out.println("******************using for each loop******************");
		
		
		int even1 = 0 , odd1=0;
		
		for (int i : a) 
		{
			if(i%2==0) 
			{
				even1++;
			}
			else 
			{
				odd1++;
			}
		}
		
		System.out.println("Total even number in array a: " + even1);
		
		System.out.println("Total odd number in array a: " + odd1);
	}

}
