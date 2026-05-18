package day3_operators;

public class OperatorsInJava {

	public static void main(String[] args) 
	{
		System.out.println("Arithmetic Operators");
		System.out.println("---------------------");
		int a=20,b=10;
		System.out.println("Sum of a & b is "+(a+b));
		System.out.println("Diff of a & b is "+(a-b));
		System.out.println("Mul of a & b is "+(a*b));
		System.out.println("Div of a & b is "+(a/b));
		System.out.println("Modulo of a & b is "+(a%b));
		System.out.println("");
		
		System.out.println("Relational Operators");
		System.out.println("---------------------");
		System.out.println(a>b);
		System.out.println(a>=b);
		System.out.println(a<b);
		System.out.println(a<=b);
		System.out.println(a==b);
		System.out.println(a!=b);
		System.out.println("");
//		
		System.out.println("Logical Operators");
		System.out.println("---------------------");
//		Returns boolean value -true/false
//		Works between 2 boolean values
		boolean x=true , y=false;
		System.out.println(x&&y);
		System.out.println(x||y);
		System.out.println(!x);
		System.out.println(!y);
		System.out.println("");
		
		boolean b1 = 10>20;
		System.out.println(b1); //false
		
		boolean b2 = 20>10;
		System.out.println(b2); //true
		
		System.out.println(b1 && b2); //false
		System.out.println(b1 || b2); //true
		System.out.println((10<20) && (20>10)); //true
		System.out.println((10<20) || (20>10)); //true
		
		System.out.println("Increament Decreament operator");
		System.out.println("-------------------------------");
		
		int c= 10;
//		c= c+1;
		c++;
		System.out.println(c);
		c--;
		System.out.println(c);
		
//		Post Increment 
		int d=10;
		int res= d++;
		System.out.println("Result of post-increatment is "+ res);//10
//		Note: In post increment first initialization will happen and
//		then value will be increases while assigning value to some variable
		System.out.println(d);
		
//		pre-increament
		int e = 10;
		int result = ++e;
		System.out.println("Result of pre-increatment is "+result);
//		Note: In pre-increment first increment will happen and 
//		then value will be initialize to some variable
		
		System.out.println("Value of e is "+e);
		
//		Decrement
//		Post-decrement
		int f= 100;
		int result1 = f--;
		System.out.println("Value of result1 post-decrement=" +result1);
		System.out.println(f);
		
//		Pre-increment
		int g = 100;
		int result2 = --g;
		System.out.println("Value of result2 pre-decrement=" +result2);
		
		
		System.out.println("Assignment Operators");
		System.out.println("---------------------");
		
//		expressions
		int h = 10;
//		h= h+ 5;
//		h+=5;
//		h-=5;
//		h*=2;
//		h/=2;
		h%=4;
		System.out.println(h);
		
		System.out.println("Conditional/ternary Operator");
		System.out.println("---------------------");
		
		int i = 100, j=50;
		int result3 = (i>j)?i:j;
		System.out.println(result3);
		
		int person_age = 18;
		String Result4 = (person_age>=15)?"Eligible":"Not eligible";
		System.out.println(Result4);
	}

}
