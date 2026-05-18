package day7_Arrays;

public class FindRepeatedNumbersinArray {

	public static void main(String[] args) {
		
		int a[]= {10,10,20,30,40,30,50};
		
		int count=0;
		
		int num=40;
		
		for(int value:a) 
		{
			if(value==num)
			{
				count++;
			}
		}
		
		System.out.println("Number of time "+num+" Repeated is:"+ count);

	}

}
