package org.tnsif.cg.c2tc.marker_interface;

public class MarkerIntDriver {

	public static void main(String[] args) {
		Registration s1 = new Student(101,"Rog",10000.00,"Java Full Stack");
		Registration s2 = new Student(102,"Jord",15000.00,"Java Full Stack with Soft skills");
		
		System.out.println("------Student Registration------");
		if(s1 instanceof Registration)
		{
			System.out.println("Student s1 registered successfully..");
			System.out.println("---------------------------------");
		}
		else
		{
			System.out.println("Student not registered..");
			System.out.println("---------------------------------");
		}
		
		if(s2 instanceof Registration)
		{
			System.out.println("Student s2 registered successfully..");
			System.out.println("---------------------------------");
		}
		else
		{
			System.out.println("Student not registered..");
			System.out.println("---------------------------------");
		}
	}
}
