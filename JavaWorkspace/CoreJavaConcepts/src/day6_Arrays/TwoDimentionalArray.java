package day6_Arrays;

public class TwoDimentionalArray {

	public static void main(String[] args) {

//		Declare two dimensional array
		System.out.println("Two dimensional array:");
		System.out.println();
//		Approach1
		int a[][] = new int[3][2]; //Here 3 are rows and 2 are column

//		How two dimensional array store values 
//		Values will be stored in matrix format like below 
//		    0     1
//		0| 100 | 200 |
//		1| 300 | 400 |
//		2| 500 | 600 |
		
//		Adding values to an array
		a[0][0]=100;
		a[0][1]=200;
		
		a[1][0]=300;
		a[1][1]=400;
		
		a[2][0]=500;
		a[2][1]=500;

//		Approach2
//							|0  , 1 |       |0  , 1 |       |0  , 1 |
		int b[][] = {  /*0*/{100,200}, /*1*/{300,400}, /*2*/{500,600} };
		
//		Imagine above array as matrix:
		
//		int b[][] = {      0   1
//						0{100,200}, 
//						1{300,400},
//						2{500,600} 
//					};
		
//		How to find size of an array
		System.out.println("length of the rows in array is or how many element are there in 2 dimentional array 'b': "+b.length); //this will return number of rows present in two dimensional array
		System.out.println("length of the column in array is or how many elements are there in each element of 2 dimentioanl array 'b': "+b[0].length); // this will return the length of 0th row which will be equal to column
		System.out.println();
		
//		How to read single value from an array using normal for loop
		
		System.out.println("Values in two dimensional array 'b' is:");
		
		for(int i=0;i<b.length;i++)  //this loop represent rows 
		{
			for(int j=0;j<b[i].length;j++) 
			{
				System.out.print("|"+b[i][j]+"|");
			}
			System.out.println();
		}

		
//		Read values from an array using Enhanced for loop
		System.out.println();
		System.out.println("Values in two dimensional array 'b' using advanced for loop");
		for(int arr[]:b) 
		{
			for(int x:arr) 
			{
				System.out.print("|"+x+"|");
			}
			System.out.println();
			
		}
		System.out.println();
		System.out.println("------------");
		System.out.println("Assignments |");
		System.out.println("------------");
		System.out.println();
		System.out.println("Assignment1: Find sum of all the element in array");
		System.out.println("----------------------------------------------------------------- |");
		
		int c[]= {1,2,3,4,5};
		
		int Sum=0;
		
		for(int index= 0;index<c.length;index++) {
			Sum+=c[index];
		}
		System.out.println("Sum of all the element in array using normal for loop "+Sum+"          |");
		
		System.out.println("                                                                  |");
		
		int sum=0;
		for(int d:c) {
			sum+=d;
		}
		System.out.println("Sum of all the element in array using advanced/for each loop is "+sum+"|");
		System.out.println("----------------------------------------------------------------- |");
		System.out.println();
		
//		assignment 2
//		find how many even numbers are there in array using normal for loop
		System.out.println("Assignment2: Find how many even and odd numbers are there in array");
		System.out.println("-----------------------------------------------------------------");
		
		int even = 0;
		int odd= 0;
		
		for(int d=0;d<c.length;d++) 
		{
			if(c[d]%2==0) 
			{
				even++;
			}
			else
			{
			    
			    odd++;
			}
		}
		System.out.println("Even numbers in array c using normal for loop are: "+even+"            |");
		System.out.println();
		System.out.println("Odd numbers in array c using normal for loop are: "+ odd+"             |");
		
//		find even & odd numbers from array using advanced for loop
		System.out.println();
		
		int even2 = 0;
		int odd2 = 0;
		
		for(int e:c) 
		{
			if(e%2==0) 
			{
				even2++;
			}
			else 
			{
				odd2++;
			}
			
		}
		System.out.println("Even numbers in array c using advanced/for each loop are: "+ even2+"     |");
		System.out.println();
		System.out.println("Odd numbers in array c using advanced/for each loop are: "+ odd2+"      |");
		System.out.println("-----------------------------------------------------------------");
	}
	

}
