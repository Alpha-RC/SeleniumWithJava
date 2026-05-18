package p_day18_TypeCasting;

//UpCasting - Converting type of the data from smaller to larger data types

// e.g  int ---> long
//      float ---> double

//DownCasting - Converting type of the data from larger to smaller data types

// e.g   long --> int
//		 double --> float


public class PrimitiveDataTypeCasting {

	public static void main(String[] args) {
		
		System.out.println("UpCasting - automatic --smaller to larger");
		
		int intvalue = 100;
		long longvalue = intvalue;
		System.out.println(longvalue);
		
		float floatvalue = 10.5F;
		double doublevalue = floatvalue;
		System.out.println(doublevalue);
		
		System.out.println();
		System.out.println("DownCasting -manual --> larger to smaller data type");
		System.out.println();
		
		System.out.println("1. long to int downcasting");
		long longvalue1 = 10000;
//		int intvalue1 = longvalue1; //cannot convert long into a int value cause long acquire larger 
//									  space that int so its impossible to store long into a int variable
		
//		So we need to first reduce the size of long variable and then need to store it into int variable
		int intvalue1 = (int) longvalue1;
		System.out.println(intvalue1);
		System.out.println();
		
		System.out.println("2. duble to float downcasting");
		double doublevalue1 = 125.55;
		float floatvalue1 = (float) doublevalue1;
		System.out.println(floatvalue1);
		
//		Example 1
		int i = 100;
		double d = i; //UpCasting
		System.out.println(d);
		
//		Example 2
		double d1 = 10.5;
		int i1 = (int) d1; //DownCasting
		System.out.println(i1); //here the decimal value 0.5 will be terminated
		
		
	}

}
