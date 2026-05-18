package oops_Concepts_day13_Encapsulation_Getters_Setters_Static_keywords;

public class AccountMain {

	public static void main(String[] args) {
		
		Account acc = new Account();
		
		Account.setAccno(1001);
		acc.setName("Rohit");
        acc.setAmount(1200000);
        
        System.out.println(acc.getAccno());
        System.out.println(acc.getName());
        System.out.println(acc.getAmount());
	}

}
