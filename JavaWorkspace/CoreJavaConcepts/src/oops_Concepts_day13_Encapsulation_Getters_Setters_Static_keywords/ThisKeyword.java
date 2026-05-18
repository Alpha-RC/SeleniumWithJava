package oops_Concepts_day13_Encapsulation_Getters_Setters_Static_keywords;

public class ThisKeyword {

	//class variables or instance variables
	int x,y; 	
	
	void setData(int x, int y)  //x and y are local variables for setData Method
	{
		this.x = x; //Here this keyword represents class
		this.y = y;
	}
	
	//Default Constructor
	ThisKeyword()
	{
		
	}
	
	//Parameterized constructor
	ThisKeyword(int x, int y) 
	{
		this.x=x;
		this.y=y;
	}
	
	void display() 
	{
		System.out.println(x+"   "+y);
	}
	
	public static void main(String[] args) {
	
		ThisKeyword th= new ThisKeyword();
		
		th.setData(10, 20);
		th.display();
		
		ThisKeyword th1 = new ThisKeyword(30, 40);
		th1.display();
	}

}
