package oops_Concepts_day13_Encapsulation_Getters_Setters_Static_keywords;

public class Account {
	
	private int accno;
	private String name;
	private double amount;
	
	public static void setAccno(int accno) 
	{
		Account acc1 = new Account(); //we can create object of a class in static method
		acc1.accno = accno;
	}
	
	public int getAccno() 
	{
		return accno;
	}
	
	public void setName(String name) 
	{
		this.name = name; //This can access private variables cause it is kind of object ref variable for class Account
	}
	
	
	public String getName() 
	{
		return name;
	}
	
	public void setAmount(double amount) 
	{
		this.amount = amount;
	}
	
	public double getAmount() 
	{
		return amount;
	}

	/*
	//Setter method
	void setAccno(int accno) 
	{
		this.accno=accno;
	}
	
	//Getter method
	int getAccno() {
		
		return this.accno;
	}
	*/
	
	

}
