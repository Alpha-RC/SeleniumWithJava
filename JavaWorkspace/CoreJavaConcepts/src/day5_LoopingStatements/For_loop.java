package day5_LoopingStatements;

public class For_loop {

	public static void main(String[] args) {
		
		//Example 1: 1.........10
		/*
		for (int i=1;i<=10;i++) 
		{
				System.out.println(1);	
		}
		*/
		
		//Example 2: print even numbers
		
//		for (int i =2;i<=10;i+=2) {
//			System.out.println(i);
//		}
		
		/*
		for (int i =1;i<=10;i++) {
			if(i%2==0)
			System.out.println(i);
		}
		*/
		
		//Example 3: Print 10.............1
		/*
		for(int i = 10;i>=1;i--) {
			System.out.println(i);
		}
		
		*/
		
//		When to use while , do while and for loop
//		Which loop is preferred to use
		
//		When we know the number of iteration in advance then for loop is often more suitable
//		When you want to execute the loop at least once then you can use do while loop
//		If you uncertain about the number of iterations and the loop termination is based on a 
//		condition then the while loop is good choice
		
		/*
		for (int i = 0; i <= 10; i++) 
		{
			System.out.println(i);
		}
		*/
		
		
		System.out.println("Even number from range 1 to 10 are");
		for(int i =2 ; i<=10 ; i++)
		{
			if(i%2==0) {
				
				System.out.print(i+" ");
			}
		}
		
		
		
		
		
	}

}
