package org.tnsif.cg.c2tc.Oops;


class Employee1
{
	private String name;
	private int empId;
	private double salary;
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	
	public int getEmpId() {
		return empId;
	}
	
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public double getSalary() {
		return salary;
	}
	
	
	
}
public class EncapsulationDriver {

	public static void main(String[] args) {
		
		System.out.println("Employee Details : ");
		System.out.println("-----------------------------");
		Employee1 e1 = new Employee1();
		e1.setName("Roger");
		System.out.println("Name : "+e1.getName());
		e1.setEmpId(101);
		System.out.println("ID : "+e1.getEmpId());
		e1.setSalary(34500.00);
		System.out.println("Salary : "+e1.getSalary());

	}

}
