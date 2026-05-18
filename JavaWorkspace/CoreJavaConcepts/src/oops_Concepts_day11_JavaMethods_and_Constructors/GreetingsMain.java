package oops_Concepts_day11_JavaMethods_and_Constructors;

public class GreetingsMain { //--> created this class which will contains main method,which will create 
//								   objects for classes created under same or diff pkges.

	public static void main(String[] args) 
	{  
//		Created main method to create Objects for Greetings	class which is in same pkg 
//		"oops_Concepts_day11_JavaMethods_and_Constructors"
		
		Greetings g1 = new Greetings(); //---> Object for class Greetings
		
//		we are able to create the object of class Greetings in class GreetingsMain because both are under 
//		same pkg and they both are public so we can access them within the pkgs
		
//      Below are the ways where we can access methods created under Greetings class using object variable 
//		created above.

		g1.m1();
		
		String s1= g1.m2(); // --> here m2 method returning some String value so storing that value into a
						    //     String variable
		
		System.out.println(s1); //--> and Printing it in console
		
		System.out.println(g1.m2()); //--> Here we re directly printing value of m2 method on console.

		g1.m3("Rohit");
		
		String s2 = g1.m4("Rohit");
		System.out.println(s2);
		
		System.out.println(g1.m4("Rohit"));
	}

}
