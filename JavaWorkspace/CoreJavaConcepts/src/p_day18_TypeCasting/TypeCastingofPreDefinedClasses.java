package p_day18_TypeCasting;

public class TypeCastingofPreDefinedClasses {

	public static void main(String[] args) {
		
		
//		ex1:
//		Object o = new String("Welcome");
//		StringBuffer sb = (StringBuffer) o; //Rule1-yes , Rule2-yes Rule3-failed
		
//		ex2:
//		String s = new String("Welcome");
//		StringBuffer sb1 = (String) s; //Rule1- failed 
		
//		ex3:
//		Object o1 = new String("Welcome");
//		StringBuffer sb2 = (StringBuffer) o1; //Rule1-yes , Rule2-yes Rule3-failed
//		
		Object o2 = new String("Welcome");
		String s1 = (String) o2;
		System.out.println(s1); //Rule 1, Rule 2 , Rule 3 = passed
	}

}
