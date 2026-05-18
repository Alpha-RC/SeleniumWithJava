package oops_Concepts_day14_Inheritance;

class Aa{
	
	int a;
	
	void display() 
	{
		System.out.println(a);
	}
}

class Bb extends Aa{
	
	int b;
	
	void show() 
	{
		System.out.println(b);
	}
}

class Cc extends Bb{
	
	int c;
	
	void print() 
	{
		System.out.println(c);
	}
}

public class MultiLevelInheritance {

	public static void main(String[] args) 
	{	
		Cc cobj = new Cc();
		
		cobj.a=10;
		cobj.b=100;
		cobj.c=1000;
		
		cobj.display();
		cobj.show();
		cobj.print();
	}
}
