package org.tnsif.cpg.c2tc.javabasics;

public class BuiltinPackage {

	public static void main(String[] args) {
		String greeting = "Hello World";
		System.out.println("StringOrigional : "+greeting);
		System.out.println("StringUpper : "+greeting.toUpperCase());
		System.out.println("StringLower : "+greeting.toLowerCase());
		
		int max = Math.max(10,22);
		double sqrt = Math.sqrt(10.5);
		
		System.out.println("Maximum is : "+max);
		System.out.println("The Sqrt is : "+sqrt);
		
	}
}
