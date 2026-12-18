package org.tnsif.cg.c2tc.final_keyword;

public class FinalOnVar {

	public static void main(String[] args) {
		final String bankName="BOB";
		final double minBal=1000;
		final long accountNo=637254785l;
		
		double balance=5000;
		double withDrawAmount=5000;
		
		System.out.println("Bank : "+bankName);
		System.out.println("Account No. : "+accountNo);
		
		if(balance-withDrawAmount >= minBal)
		{
			balance-=withDrawAmount;
			System.out.println("Withdraw : "+withDrawAmount);
		}
		else
		{
			System.out.println("Insufficient balance");
		}
		System.out.println("Balance : "+balance);

	}

}
