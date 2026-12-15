package org.tnsif.cg.c2tc.Oops;

class Employee
{
	int empId;
	String empName;
	String department;
	double salary;
	
	Employee(){
		
	}
	public Employee(int empId) {
		super();
		this.empId = empId;
	}
	public Employee(int empId, String empName) {
		super();
		this.empId = empId;
		this.empName = empName;
	}
	public Employee(int empId, String empName, String department) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.department = department;
	}
	public Employee(int empId, String empName, String department, double salary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.department = department;
		this.salary = salary;
	}
	
	void dispDetails() {
		System.out.println("Employee ID : "+empId);
		System.out.println("Employee Name : "+empName);
		System.out.println("Employee Department : "+department);
		System.out.println("Employee salary : "+salary);
	}
}

public class ConstructorOverload {

	public static void main(String[] args) {
		Employee emp = new Employee(101);
		Employee emp1 = new Employee(102,"Doom");
		Employee emp2 = new Employee(103,"Thor","Avengers");
		Employee emp3 = new Employee(104,"Knull","Avarangers",9999.00);
		Employee emp5 = new Employee();
		
		System.out.println("Employees Details..");
		System.out.println("=====================================");
		emp.dispDetails();
		System.out.println("-------------------------------------");
		emp1.dispDetails();
		System.out.println("-------------------------------------");
		emp2.dispDetails();
		System.out.println("-------------------------------------");
		emp3.dispDetails();
		System.out.println("-------------------------------------");
		emp5.dispDetails();
		System.out.println("-------------------------------------");

	}

}
