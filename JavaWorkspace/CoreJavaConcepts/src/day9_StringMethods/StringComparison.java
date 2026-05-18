package day9_StringMethods;

public class StringComparison {

	public static void main(String[] args) 
	{	
		
System.out.println("____________________________________________________________________________________________________________");		

//		Case1:
		System.out.println("String comparison when value is assigned during variable decleration");
		String s1 = "Welcome";
		String s2 = "Welcome";
		
		System.out.println("s1 = "+ s1);
		System.out.println("s2 = "+ s2);
		
		System.out.println("s1==s2: " + (s1==s2));
		System.out.println("s1.equals(s2): " + s1.equals(s2));

System.out.println("____________________________________________________________________________________________________________");		

		System.out.println("String comparison when value is assigned during object creation");
		
//		Case 2:
		String s3 = new String("Welcome");
		String s4 = new String("Welcome");
		
		System.out.println("s3 = "+ s3);
		System.out.println("s4 = "+ s4);

		System.out.println("s3==s4: "+(s3==s4)); //false cause == operator used to compare objects
		System.out.println(s3.equals(s4)); //true cause equals() method used to compare values 
		
System.out.println("____________________________________________________________________________________________________________");

		System.out.println("Comparing String Variable and String Object values with operator '==' and equals() method");
//		Case 3:
		String s5 = "ABC";
		String s6 = new String("ABC");
		
		System.out.println(s5==s6); //false
		System.out.println(s5.equals(s6)); //true this will only compare values
		
System.out.println("____________________________________________________________________________________________________________");

//		case 4:
		String s7 = "abc";
		String s8 = new String("abc");
		String s9 = s8;
		
		System.out.println(s7==s8);
		System.out.println(s7.equals(s8));
		
		System.out.println(s8==s9); //true - Here s8 and s9 are referring to same object 
		System.out.println(s7==s9); //False - cause here s7 is variable value and s9 is a object
		
System.out.println("____________________________________________________________________________________________________________");
	
	}

}
