package org.tnsif.cg.c2tc.super_this_instanceof;

class Person
{
	private String name;
	private int age;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	
}
public class ThisKeyword {

	public static void main(String[] args) {
		Person p1 = new Person();
		p1.setName("MightGuy");
		p1.setAge(35);
		System.out.println("First Person Details : ");
		System.out.println("Name : "+p1.getName());
		System.out.println("Age : "+p1.getAge());
		
		System.out.println("---------------------------");
		
		Person p2 = new Person();
		p2.setName("Kakashi");
		p2.setAge(34);
		System.out.println("Second Person Details : ");
		System.out.println("Name : "+p2.getName());
		System.out.println("Age : "+p2.getAge());

	}

}
