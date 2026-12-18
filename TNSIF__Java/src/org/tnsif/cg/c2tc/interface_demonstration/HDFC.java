package org.tnsif.cg.c2tc.interface_demonstration;

public class HDFC implements Bank {

	double balance=6000;
	@Override
	public void deposit(double amount) {
		balance+=amount;
		System.out.println("------HDFC------");
		System.out.println("Deposit amount : "+amount);
		System.out.println("Total balance : "+balance);
		
	}

	@Override
	public void withDraw(double amount) {
		System.out.println("------HDFC------");
		if(amount <= balance)
		{
			balance-=amount;
			System.out.println("Withdraw amount : "+amount);
			System.out.println("Total balance : "+balance);
		}
		else
		{
			System.out.println("Withdraw amount : "+amount);
			System.out.println("Insufficient Balance..");
		}
		
	}

	@Override
	public double getInterestRate() {
		System.out.println("------HDFC------");
		return 7.8;
	}

}
