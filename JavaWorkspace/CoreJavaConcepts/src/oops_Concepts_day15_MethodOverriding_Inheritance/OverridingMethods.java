package oops_Concepts_day15_MethodOverriding_Inheritance;

class Bank
{	
	Double roi()
	{
		return 0.0;
	}
}

class ICICI extends Bank
{	
	Double roi() //--> Here roi method from class Bank is overridden and return value is changed
	{
		return 10.5;
	}
}

class SBI extends Bank
{	
	Double roi() //--> Here roi method from class Bank is overridden and return value is changed
	{
		return 11.5;
	}
}


public class OverridingMethods 
{
	public static void main(String[] args) 
	{	
		ICICI ic = new ICICI();
		System.out.println(ic.roi()); //Output: 10.5
		
		SBI sb = new SBI();
		System.out.println(sb.roi()); //Output: 11.5
	}
}