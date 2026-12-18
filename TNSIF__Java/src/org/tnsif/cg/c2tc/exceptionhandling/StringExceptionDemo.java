package org.tnsif.cg.c2tc.exceptionhandling;

public class StringExceptionDemo {

	public static void main(String[] args) {
		String s = "Hello";
		System.out.println(s);
		
		try {
			char a = s.charAt(5);
			System.out.println(a);
		}
		catch(StringIndexOutOfBoundsException e)
		{
			System.out.println(e);
		}
		
	}
}
