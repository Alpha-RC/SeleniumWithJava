package oops_Concepts_day13_Encapsulation_Getters_Setters_Static_keywords;

public class StaticKeywordwithSeparateMainMethod {

	public static void main(String[] args) 
	{
//		Here we can't access static methods and variables directly from another class 
		/*
		System.out.println(a);
		m1();
		main();
		*/
		
//		instead we need to specify class name of those static method cause these 2 classes are in same package
		System.out.println(StaticKeywordwithMainMethod.a);
		StaticKeywordwithMainMethod.m1();
		StaticKeywordwithMainMethod.main();
		
//		We cannot access class variable b and class method m2  directly from StaticKeywordwithMainMethod class cause they are not static 
//		& from this static main method, to access non-static variables and methods we need to create object of class in static method 
//		so we need to create an object reference variable of class StaticKeywordwithMainMethod to access them 
		
//		System.out.println(b);
//		m2();
		
		StaticKeywordwithMainMethod sk = new StaticKeywordwithMainMethod();
		System.out.println(sk.b);
		sk.m2();
		sk.m3();

	}

}
