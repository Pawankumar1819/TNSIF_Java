package org.tnsif.cg.c2tc.interface_demonstration;

public class SBI implements Bank{

	double balance=5000;
	@Override
	public void deposit(double amount) {
		balance+=amount;
		System.out.println("------SBI------");
		System.out.println("Deposit amount : "+amount);
		System.out.println("Total balance : "+balance);
	}

	@Override
	public void withDraw(double amount) 
	{
		System.out.println("------SBI------");
		if(amount <= balance)
		{
			balance-=amount;
			System.out.println("Withdraw amount : "+amount);
			System.out.println("Total balance : "+balance);
		}
		else
		{
			System.out.println("Insufficient Balance..");
		}
		
	}

	@Override
	public double getInterestRate() {
		System.out.println("------SBI------");
		return 7.4;
	}

}
