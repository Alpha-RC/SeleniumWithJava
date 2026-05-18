package day4_conditionalStatements;

public class SwitchCase {

	public static void main(String[] args) {
		
		//Declaring variable which will store the number of week days
		int dayno = 10;
		
		switch (dayno) 
		{
			case 1:
				System.out.println("Monday");
				break;
				
			case 2: 
				System.out.println("Tuesday");
				break;
				
			case 3:
				System.out.println("Wednesday");
				break;
				
			case 4:
				System.out.println("Thursday");
				break;
				
			case 5:
				System.out.println("Firday");
				break;
				
			case 6:
				System.out.println("Saturday");
				break;
				
			case 7:
				System.out.println("Sunday");
				break;
				
			default:
				throw new IllegalArgumentException("Invalid week day number: " + dayno);
		}
		
		
		
		/*
		switch(dayno) 
		{
			case 1: 
				System.out.println("Sunday");
			break;
			
			case 2: 
				System.out.println("Monday");
			break;
			
			case 3: 
				System.out.println("Monday");
			break;
				
			case 4: 
				System.out.println("Monday");
			break;
			
			case 5: 
				System.out.println("Monday");
			break;
			
			case 6: 
				System.out.println("Monday");
			break;
			
			case 7: 
				System.out.println("Monday");
			break;
			
			default: System.out.println("Invalid Day Number");
		}
		*/

	}

}
