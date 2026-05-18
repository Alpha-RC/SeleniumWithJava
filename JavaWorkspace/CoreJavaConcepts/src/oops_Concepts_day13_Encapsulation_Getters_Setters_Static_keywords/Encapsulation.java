package oops_Concepts_day13_Encapsulation_Getters_Setters_Static_keywords;

public class Encapsulation {

//_______________________________________________________________________________________________________________

//	Declaring class variables:
	
//	These variables are private which means scope of these variables are limited to this class only and can only
//	be accessed by this classes methods
	private int accountNo;
	private String name;
	private double amount;
//_______________________________________________________________________________________________________________

//_______________________________________________________________________________________________________________

//	Creating methods to set and get the values of the above class variables manually:
	
//	1. Set method for accountNo variable:
	void setAccNo (int accountNo) 
	{
		this.accountNo = accountNo;
	}
	
//	2. Get method for accountNo variable:
	int getAccNo()
	{
		return this.accountNo;
	}

//_______________________________________________________________________________________________________________

	
//	So drawback of these private variables is that, if number of variables are more then this needs multiple
//	setter and getter methods which is time consuming
	
//	to overcome this we can create getter and setter methods for these variables in eclipse at one shot
//	in eclipse go to Source menu --> then we have an option of "generate getters and setters" --> Select the 
//	variables for which you want get and set methods --> click on generate button
	
	public void setAccountNo(int accountNo) 
	{
		this.accountNo = accountNo;
	}
	
	public int getAccountNo()
	{
		return accountNo;
	}

	public void setName(String name)
	{
		this.name = name;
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
//_______________________________________________________________________________________________________________	

}