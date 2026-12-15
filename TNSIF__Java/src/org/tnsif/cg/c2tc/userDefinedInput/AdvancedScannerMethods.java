package org.tnsif.cg.c2tc.userDefinedInput;

import java.util.Scanner;

public class AdvancedScannerMethods {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			
			System.out.println("Enter the amount..");
			
			while(sc.hasNext())
			{
				if(sc.hasNextInt())
				{
					int amount = sc.nextInt();
					System.out.println("Total int balance = "+amount);
					sc.nextLine();
				}
				else if(sc.hasNextDouble())
				{
					double damount = sc.nextDouble();
					System.out.println("Total double balance : "+damount);
					sc.nextLine();
				}
				else
				{
					String txt = sc.next();
					
					if(txt.equals("exit"))
					{
						break;
					}
					System.out.println("Invalid amount !");
				}
			}
			sc.close();
			
		}
}
