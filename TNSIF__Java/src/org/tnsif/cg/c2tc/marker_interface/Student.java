package org.tnsif.cg.c2tc.marker_interface;

public class Student implements Registration{

	private int id;
	private String name;
	private double fees;
	private String course;
	
	public Student(int id, String name, double fees, String course) {
		super();
		this.id = id;
		this.name = name;
		this.fees = fees;
		this.course = course;
	}
	
	
}
