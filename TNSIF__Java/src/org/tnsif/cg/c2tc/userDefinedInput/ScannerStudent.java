package org.tnsif.cg.c2tc.userDefinedInput;

import java.util.Scanner;

public class ScannerStudent {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter student name : ");
		String name=sc.nextLine();
		
		System.out.println("Enter the age : ");
		int age = sc.nextInt();
		
		System.out.println("Enter student ph.no : ");
		long phno = sc.nextLong();
		
		System.out.println("Enter the height : ");
		float height = sc.nextFloat();
		
		System.out.println("Are you student : ");
		boolean isStudent = sc.nextBoolean();
		
		System.out.println("Enter student grade : ");
		char grade = sc.next().charAt(0);
		
		System.out.println("Enter the stipend amount : ");
		double stipend = sc.nextDouble();
		
		System.out.println("Enter student marks out of hundred : ");
		short marks = sc.nextShort();
		
		
		System.out.println("Student name is : "+name);
		System.out.println("The age is : "+age);
		System.out.println("The ph.no is : "+phno);
		System.out.println("The student height is : "+height);
		System.out.println("Is Student : "+isStudent);
		System.out.println("Student grade : "+grade);
		System.out.println("Stipend amount : "+stipend);
		System.out.println("Marks is : "+marks+"/100");

	}

}
