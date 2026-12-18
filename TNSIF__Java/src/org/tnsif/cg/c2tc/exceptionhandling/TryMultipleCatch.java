package org.tnsif.cg.c2tc.exceptionhandling;

public class TryMultipleCatch {

	public static void main(String[] args) {
		int num[] = new int[5];
		num[0]=10;
		num[1]=10;
		num[2]=20;
		num[3]=30;
		num[4]=40;
		
		try {
		num[9] = 50/0;
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println(e);
		}
		catch(ArithmeticException e)
		{
			System.out.println(e);
		}
	}
}
