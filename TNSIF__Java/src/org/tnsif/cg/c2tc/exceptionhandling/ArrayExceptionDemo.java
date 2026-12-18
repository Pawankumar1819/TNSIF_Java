package org.tnsif.cg.c2tc.exceptionhandling;

import java.util.Scanner;

public class ArrayExceptionDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[] = new int[5];
	
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		
		try {
			System.out.println(arr[6]);
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println(e);
		}
		
	}
		
}
