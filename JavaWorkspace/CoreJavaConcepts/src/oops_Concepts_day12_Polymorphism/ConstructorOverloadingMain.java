package oops_Concepts_day12_Polymorphism;

public class ConstructorOverloadingMain {

	public static void main(String[] args) {
		
		ConstructorOverloading cnst1 = new ConstructorOverloading();
		System.out.println(cnst1.volume());
		
		ConstructorOverloading cnst2 = new ConstructorOverloading(5.5, 4.5, 9.8);
		System.out.println(cnst2.volume());
		
		ConstructorOverloading cnst3 = new ConstructorOverloading(1.09);
		System.out.println(cnst3.volume());
	}

}
