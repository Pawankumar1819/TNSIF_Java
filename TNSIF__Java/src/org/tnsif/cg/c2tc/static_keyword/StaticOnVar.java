package org.tnsif.cg.c2tc.static_keyword;

class Student
{
	static String collegeName="TNSIF";
	static int totalStudents=0;
	String name;
	
	Student(String name)
	{
		this.name=name;
		totalStudents++;
	}
	
	void show() {
		System.out.println("Name : "+name+" | "+" College Name : "+collegeName);
	}
}
public class StaticOnVar {

	public static void main(String[] args) {
		Student s1 = new Student("Naruto");
		Student s2 = new Student("Hinata");
		
		s1.show();
		s2.show();
		System.out.println("Total students enrolled : "+Student.totalStudents);

	}

}
