package oops_Concepts_day11_JavaMethods_and_Constructors;

public class StudentMain {

		public static void main(String[] args) 
		{
		
		Student stu =new Student(); 
// 		Here while creating object default constructor of class will
//		be called if it is declared in that class
		
//		so in this case in class Student there is a default constructor defined so it will be 
//		called upon object creation
		
//		1) Assign data using object reference variable
		
		stu.sid = 1;
		stu.sname = "Rohit";
		stu.grade = 'A';
		
		stu.printStudentData();
		
		
//		2) assigning values using user defined methods
		
		stu.setStudentData(2, "Nikita", 'B');
		
		stu.printStudentData();
		
		
//		3) assign values using constructor 

//		we have created constructor method in class Student and it asks for 3 parameters
//		so while creating object reference variable we need to send these values so that
//		constructor can perform its operations on these values
		
		Student stu1 = new Student(3, "Hansika", 'c');
		stu1.printStudentData();
	}

}
