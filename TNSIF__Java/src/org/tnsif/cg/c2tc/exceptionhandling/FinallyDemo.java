package org.tnsif.cg.c2tc.exceptionhandling;

public class FinallyDemo {
	public static void main(String[] args) {
		try
		{
			int data=100/0;
		}catch(ArithmeticException e)
		{
			System.out.println(e);
		}
		finally
		{
			System.out.println("Finally will print regardless in exception..");
		}
	}
}
