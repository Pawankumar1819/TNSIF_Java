package org.tnsif.cg.c2tc.exceptionhandling;

import java.io.FileNotFoundException;

public class ThrowAndThrowsDemo {
	public static void main(String[] args) {
		 int age = 15;
		 
		 if(age < 18)
		 {
			 throw new ArithmeticException("Non-Eligible for voting..");
		 }
		 else
		 {
			 System.out.println("Eligible for voting..");
		 }
		 
		 try {
			fileRead();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 nullInit();
	}
	
	public static void fileRead() throws FileNotFoundException
	{
		System.out.println("This method throws file not found exception..");
	}
	
	public static void nullInit() throws NullPointerException
	{
		System.out.println("This method can throw null pointer exception..");
	}
}
