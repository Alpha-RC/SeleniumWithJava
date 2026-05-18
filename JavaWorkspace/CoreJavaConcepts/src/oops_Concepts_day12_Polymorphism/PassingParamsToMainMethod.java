package oops_Concepts_day12_Polymorphism;

public class PassingParamsToMainMethod
{

	public static void main(String[] args) {
		
//		Reading values from 'args' which main method is accepting:
		for (String x: args) 
		{
			System.out.print(x+" ");
		}
		System.out.println();
		
		System.out.println(args.length);

	}

}
