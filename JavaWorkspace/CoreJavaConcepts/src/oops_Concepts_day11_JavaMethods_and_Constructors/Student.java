package oops_Concepts_day11_JavaMethods_and_Constructors;

public class Student{

//	Declaring Class variables:
	int sid; 
	String sname;
	char grade;
	
//	Creating method to assign the data to above class variables: 
	void setStudentData(int id, String name, char grd) 
	{
		sid=id;
		sname=name;
		grade=grd;
	}

//	Creating a method for printing the data of class variables:
	void printStudentData() 
	{
		System.out.println(sid+"  "+sname+"  "+grade);
	}
	
//	This is a constructor method which will not return anything
//	Note: Constructor name is same as class name and we don't need to mention any type to the 
//	      method, it can't return any type of data and also we can ask for any type of parameters 
//		  while creating class object under main method
	
	
//	Default Constructor
	
//	This constructor will be called when the object of this class will be created
	
//	so in StudentMain class we have created an object of this class as line 8

//	so new Student() will create the object and also will call this constructor:
	
	Student()
	{
		System.out.println("This is Default constructor");
	}
	
//	Parameterized constructor 
	
//	For this Parameterized constructor we need to create the object of this class
//	and need to send these below type of parameters:
	
	Student(int id, String name, char grd)
	{
		sid=id;
		sname=name;
		grade=grd;
	}
	
//	Note: If we have parameterized constructor then default constructor needs to be
//	created in class if we are creating the normal object which is not asking for any parameters such as line 8 
//	class StudentMain
}
