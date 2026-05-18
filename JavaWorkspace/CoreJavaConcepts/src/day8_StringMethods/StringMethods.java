package day8_StringMethods;

public class StringMethods {

	public static void main(String[] args) {
		
		System.out.println("String Methods:");
		System.out.println("-------------------------------------------------------------------------");
//		String s = "Welcome";
		
		String s= new String("Welcome"); //new approach to declare String
		
		System.out.println(s);
		
		System.out.println("-------------------------------------------------------------------------");
		
//		Length() method - will return length of the variable
		System.out.println("1. Length() Method");
		System.out.println("Length of the String is:"+s.length());
		
		System.out.println("-------------------------------------------------------------------------");
		
		System.out.println("2. Concat() Method");
		
//		Concat() - join 2 strings
		String firstname = "Rohit";
		String lastname = "Chillal";
		System.out.println(firstname+lastname);
		System.out.println(firstname.concat(lastname));
		
//		Join multiple string using concat method
		String fn= "Rohit" , mn = "Vijay" , ln="Chillal";
		
		System.out.println(fn+mn+ln);
		System.out.println(fn.concat(mn).concat(ln));
		System.out.println(fn.concat(mn.concat(ln)));
		
		System.out.println("-------------------------------------------------------------------------");
		
		System.out.println("3. Trim() Method");
//		Trim - this will remove spaces from left and right side of the string.
		String space = "   Welcome   ";
		System.out.println("Before trimming:"+space+" &  the length of the string is: "+ space.length());
		
//		System.out.println(space.length());
		System.out.println("After trimming: "+space.trim()+" & the length of the string is: "+ space.trim().length());
		
		System.out.println("-------------------------------------------------------------------------");
		
		System.out.println("4. charAt() method");
//		charAt() method: Returns a character based on index ,here index starts with 0
		System.out.println(space.charAt(6));
		
		System.out.println("-------------------------------------------------------------------------");
		
		System.out.println("5. contains() method");
//		Contains method- It returns substring if it is present in the actual string 
//						 e.g. if we need to check if string contains particular character or not or any substring
//						 It will return boolean value true or false
		
		String str = "ABCDEFG";
		System.out.println(str.contains("ABCE"));
		
		System.out.println("-------------------------------------------------------------------------");
		
		System.out.println("6. equals() & equalsIgnoreCase() methods");
//		equals()- Case sensitive , equalsIgnoreCase() - case in-sensitive - Compare two string values
//		Return boolean value true or false
		
		String str1 = "Welcome" , str2 = "welcome";
		System.out.println(str1.equals(str2));
		
		System.out.println(str1.equalsIgnoreCase(str2));
		
		System.out.println("----------------------------------------------------------------------");
		
		System.out.println("7. replace() method");
//		replace() -  we can replace single character/sequence of characters in a string
		
		String str3 = "Welcome to Selenium Java Python Automation";
		System.out.println("Before replacing String is: " + str3);
		
		System.out.println();
		str3= str3.replace('e', 'X');
		System.out.println("After replacing e ith X: "+ str3);
		System.out.println();
		System.out.println("After replacing python with C#: " + str3.replace("Python", "C#"));
				
		System.out.println("----------------------------------------------------------------------");
		
		System.out.println("8. Substring() method");
		
//		Substring() method - extract substring from the main string
		String substr = "Welcome";
		
//		Staring index ->  0  1  2  3  4  5  6
//		String        ->  W  E  L  C  O  M  E
//		Ending index  ->  1  2  3  4  5  6  7
		
		System.out.println(substr.substring(3/*starting index*/, 7/*ending index*/));
		System.out.println("----------------------------------------------------------------------");
		
		System.out.println("9. toUpperCase() & to lowerCase() methods");
//		toUpperCase() & to lowerCase() methods - it will convert the case of the string
		
		String str4 = "welcome";
		System.out.println("Converting " + str4 +" to Upper case");
		System.out.println(str4.toUpperCase());
		
		String str5= "WELCOME";
		System.out.println("Converting " + str5 +" to Lower case");
		System.out.println(str4.toLowerCase());
		
		System.out.println("----------------------------------------------------------------------");
		
		System.out.println("10. Split() method");
//		Split() method - Split/Divide the string into multiple parts based on the delimeter.
		
		String email = "rohitchillal0722@gmail.com";
		System.out.println("before spliting: "+ email);
		
		String a[] = email.split("@"); // when we split a string it will be divided into multiple strings 
//										  so in order to store those values we need to store it in string array
		System.out.println("Split values are: "+a[0] +" & " + a[1]);
		
//		EX2:
		String amount = "$15,20,55"; //Output should be 152055
		System.out.println(amount.replace("$", "").replace(",", ""));
		
//		EX3:
		String str6= "abc,123@xyz";  //Output should be abc , 123 & xyz
		
		String a1[] = str6.split(","); // abc , 123@xyz
		
		System.out.println(a1[0]+a1[1]);
//		System.out.println(a1[1]);
		
		String a2[] = a1[1].split("@");
		
		System.out.println(a2[0]);
		System.out.println(a2[1]);
		
		System.out.println("Output:");
		System.out.println(a1[0] + ","+ a2[0]+ ","+ a2[1]);
		
		String str7 = "abc,123@xyz";
		System.out.println(str7.split(",")[0] + "," + str7.split(",")[1].split("@")[0]+ ","+ str7.split(",")[1].split("@")[1]);
		
//		Ex4
		String str8 = "abc 123 xyz";
		System.out.println(str8.split(" ")[0] + ","+str8.split(" ")[1]+","+str8.split(" ")[2]);
		
		System.out.println("----------------------------------------------------------------------");
		
		System.out.println("problem");
		String myname = "Rohit Chillal";
		
		System.out.println(myname.contains("rohit")); 
		System.out.println(myname.toLowerCase().contains("rohit"));
		System.out.println(myname.replace('R', 'r').contains("rohit"));
	}

}
