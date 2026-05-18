package oops_Concepts_day10_ClassesandObjects;

public class StudentMain {

	public static void main(String[] args)
	{
//		Creating object with Reference Variable
		Student std = new Student();
		
//		In above statement new Student(); this is creating a object of class Student which is in same pkg of class
//		StudnetMain and it is public so we can create its object in StudentMain Class and new will allocate memory
//		to it
//		now we are storing this object or referencing this object to variable called 'std' and its type is
//		Student only
		
//		Accessing Variables and Methods of class Student:
		
		std.sid     = 1;
		std.name    = "Rohit";
		std.grade   = 'A';
		
		std.printStudentData();
		
//______________________________________________________________________________________________________________________________________________________________________		

//		Creating object without reference variable:
		new Student();
		
//		So now if we want to access the variables and methods of the class 
//		then we can access it like below
		
		new Student().grade = 'A'; 
		new Student().name  = "Rohit";
		new Student().sid   = 111;
		
		new Student().printStudentData();
//		Above statement will not print any value cause in java 
//		each Object is diff than others and each value will be stored for that particular object
		
	}

}
