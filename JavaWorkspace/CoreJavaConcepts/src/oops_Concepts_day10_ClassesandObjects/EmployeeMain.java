package oops_Concepts_day10_ClassesandObjects;

public class EmployeeMain {

	public static void main(String[] args) 
	{
		
      Employee emp1 = new Employee();
      
        emp1.eid=101;
		emp1.ename= "Rohit1";
		emp1.job="QA";
		emp1.salary=50000;
		
//		emp1.DisplayEmployeeData();
		
		System.out.println("________________________________________________________________");
		
		Employee emp2 = new Employee();
		emp2.eid=102;
		emp2.ename="Rohit2";
		emp2.job="Developer";
		emp2.salary=60000;
		
//		emp2.DisplayEmployeeData();
	}

}
