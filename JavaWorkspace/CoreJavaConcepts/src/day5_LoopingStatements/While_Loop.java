package day5_LoopingStatements;


public class While_Loop {

	public static void main(String[] args) {
	
//-------------------------------------------------------------------------------------------------------		
	
		//to print 1 to 10 values
		
		int a =1; //initialization
		
		while(a<=10)// condition
		{ 
			System.out.println(a);
			a++; //increment
		}
		
		
//-------------------------------------------------------------------------------------------------------
		
		//to print values form 10 to 1
				  
		int b = 10;
		
		while(b>=1) 
		{
			System.out.println(b);
			b--;
		}
		
		
//-------------------------------------------------------------------------------------------------------		
		
		//Print Hello world 10 times using while loop
		
		
		int i =1 ;
		
		while (i<=10) 
		{
			System.out.println("Hello World");
			i++;
		}
		

//-------------------------------------------------------------------------------------------------------		
		
		//Print even numbers from 1 to 10
		//Method 1
			
		int j = 2;
		while (j<=10) 
		{
			System.out.println(j);
			j+=2; //j = j+2;
		} 
		

		//Method 2
		int num = 1;
		System.out.println("Below are the odd numbers from 1 to 10:");
		while (num<=10) 
		{
			if(num%2==0) 
			{
				System.out.println(num);
			}
			num++;
			
		}
		

//-------------------------------------------------------------------------------------------------------
		
		//Print odd numbers from 1 to 10
		
		int k = 1;
		System.out.println("Below are the odd numbers from 1 to 10");
		while(k<=10) 
		{
			if(k%2!=0) 
			{
				System.out.println(k);
			}
			k++;
		}
		

//-------------------------------------------------------------------------------------------------------

		//Print 10 to 1 numbers
		
		int l =10;
		while(l>=1) 
		{
			System.out.println(l);
			l-=1; //l--;
		}
		
		
//-------------------------------------------------------------------------------------------------------
		

	}

}
