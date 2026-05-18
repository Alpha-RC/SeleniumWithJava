package oops_Concepts_day10_ClassesandObjects;

public class Employee {
	
//	Declaring variables under class
	
	int eid;
	String ename;
	String job;
	int salary;
	
//	Creating method in class which will return nothing
	
	void DisplayEmployeeData() 
	{
		System.out.println("employee id: "+ eid);
		System.out.println("employee name: "+ename);
		System.out.println("employee job: "+job);
		System.out.println("employee salary: "+salary);
		
	}
	
//  Below is the main method for class employee
	public static void main(String[] args)
 	{
//		we can only create an object of a class in static methods in order to access non static methods and class 
//		variables
		Employee emp1 = new  Employee(); //Object creation of class Employee
		
//		So now above object can assign values to the variable of class Employee and can access the methods also
//		depending upon its access modifier
		
//		we can assign values to class variables like below
		
		emp1.eid=101;
		emp1.ename= "Rohit";
		emp1.job="QA";
		emp1.salary=50000;
		
		emp1.DisplayEmployeeData();
		
		
		System.out.println();
		
		Employee emp2 = new Employee();
		emp2.eid=102;
		emp2.ename="Rohit";
		emp2.job="Developer";
		emp2.salary=60000;
		
		emp2.DisplayEmployeeData();
	}

}
