package org.tnsif.cg.c2tc.super_this_instanceof;

class Person4
{
	
}

class Employee4 extends Person4
{
	
}

class Manager4 extends Employee4
{
	
}


public class InstanceOf {

	public static void main(String[] args) {
		Person4 per = new Person4();
		Employee4 emp = new Employee4();
		Manager4 mgr = new Manager4();
		
		System.out.println(per instanceof Person4);
		System.out.println(emp instanceof Employee4);
		System.out.println(mgr instanceof Manager4);
		System.out.println(mgr instanceof Person4);
		System.out.println(per instanceof Manager4);
		

	}

}
