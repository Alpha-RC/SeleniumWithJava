package p_day17_WrapperClasses;

public class DataConversions {

	public static void main(String[] args) 
	{
		
//*************************************************************************************************************************************************

		System.out.println("----------------------------Un-Boxing Concept---------------------------");
		System.out.println("Scenario 1: Convert String to --> integer, double, boolean, char formats i.e. Object to Pimitive");
		System.out.println();
		
//*************************************************************************************************************************************************
		
		System.out.println("String --> int");
		String s="Welcome"; // Cannot convert to a number cause s has alphabets as string value
		
		String s1 = "10"; //Can be converted to number
		String s2 = "20"; 
		
		int sum = Integer.parseInt(s1)+Integer.parseInt(s2);
		System.out.println(sum);
		
		System.out.println(Integer.parseInt(s1)+Integer.parseInt(s2));
		System.out.println();

//*************************************************************************************************************************************************

		System.out.println("String --> decimal");
		String s3 = "10.5";
		String s4 = "5.15";
		
		double sum1 = Double.parseDouble(s3)+ Double.parseDouble(s4);
		System.out.println(sum1);
		
		System.out.println(Double.parseDouble(s3)+Double.parseDouble(s4));
		System.out.println();
		
//*************************************************************************************************************************************************
		
		System.out.println("String --> boolean");
		String s5 = "true";
		String s6 = "false";
		
		Boolean bobj =Boolean.parseBoolean(s5)||Boolean.parseBoolean(s6);
		System.out.println(bobj);
		System.out.println();

//*************************************************************************************************************************************************

		System.out.println("String --> char");
		String s7 = "A"; //Cannot convert String into a Character obj
		System.out.println("Cannot convert String to char");
		System.out.println();
		
//		Character.parse --> we don't have any parseCharacter type of method to convert String into a Character

//		instead we have toCharArray method in String class itself to convert the String into a char Array
		s7.toCharArray();

//*************************************************************************************************************************************************

		System.out.println("----------------------Auto-Boxing Concept------------------------");
		System.out.println("Scenario 2: Convert integer,double,boolean,char --> String format i.e. Pimitive to Object");
		
//*************************************************************************************************************************************************
		
		System.out.println("Int --> String");
		int a=10;
		String s8 = String.valueOf(a);
		System.out.println(s8+s8);
		System.out.println();

//*************************************************************************************************************************************************

		System.out.println("double --> String");
		double b= 10.14;
		String s9 = String.valueOf(b);
		System.out.println(s9+s9);
		System.out.println();
		
//*************************************************************************************************************************************************
		
		System.out.println("boolean --> String");
		boolean bool = true;
		String s10 = String.valueOf(bool);
		System.out.println(s10+s10);
		System.out.println();
		
//*************************************************************************************************************************************************
		
		System.out.println("char --> String");
		char c = 'A';
		String s11 = String.valueOf(c);
		System.out.println(s11+s11);
		System.out.println();
		
//*************************************************************************************************************************************************
	
		System.out.println("int --> double format conversion");
		int x = 10;
		System.out.println("Original value:"+x);
		double y = x;
		System.out.println("After converting into a double:"+y);
		System.out.println();
		
//*************************************************************************************************************************************************
		
		System.out.println("double --> int format conversion");
		double d = 10.6;
//		int i = d;
		System.out.println("Here we cant convert/store double into int, error will be Type mismatch: cannot convert from double to int");
		System.out.println("So we need to use typeCasting concept");
		
		int i = (int)d;
		System.out.println("After type casting double to int value is:"+i);
		System.out.println("It will remove the decimal values");
		
//*************************************************************************************************************************************************
	
	}

}
