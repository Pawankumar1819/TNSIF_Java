package org.tnsif.cg.c2tc.userDefinedInput;

import java.util.Scanner;

public class ScannerClass {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your name : ");
		String name = sc.nextLine();
		System.out.println("The name is : "+name);
		
		
		System.out.println("Enter your age : ");
		int age=sc.nextInt();
		System.out.println("The age is : "+age);
		
		System.out.println("Enter the grade : ");
		char grade=sc.next().charAt(0);
		System.out.println("The grade is : "+grade);
		
		sc.close();

	}

}
