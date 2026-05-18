package oops_Concepts_day13_Encapsulation_Getters_Setters_Static_keywords;

public class EncapsulationMain {

	public static void main(String[] args) {
		
		Encapsulation obj = new Encapsulation();
		
		obj.setAccountNo(111);
		System.out.println(obj.getAccountNo());
		
		obj.setAmount(400.04);
		System.out.println(obj.getAmount());
		
		obj.setName("Rohit");
		System.out.println(obj.getName());

	}

}
