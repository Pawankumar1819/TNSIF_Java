package org.tnsif.cg.c2tc.Oops;

class BankAccount2
{
	double balance=10000.00;
	
	void deposit(double amount)
	{
		if(amount > 100)
		{
			balance+=amount;
			System.out.println("Deposit amount : "+amount);
			System.out.println("Total Balance : "+balance);
		}
	}
	
}

class SavingsAccount1 extends BankAccount2
{
	void calculateInterest(double amount, double rate)
	{
		double interestAmount=amount*rate/100;
		double totalAmount=amount+interestAmount;
		System.out.println("Deposit Amount : "+amount);
		System.out.println("Interest amount : "+interestAmount);
		System.out.println("Total Amount : "+totalAmount);
	}
}

class CurrentAccount extends BankAccount2
{
	double overDraftLimit=10000;
	void withdraw(double amount)
	{
		if(amount <= balance+overDraftLimit)
		{
			balance=balance-amount;
			System.out.println("Withdraw Amount : "+amount);
			System.out.println("Total balance(including ODL) : "+balance);
		}
	}
}

public class HierarchicalInheritance {

	public static void main(String[] args) {
		SavingsAccount1 sav = new SavingsAccount1();
		CurrentAccount cur = new CurrentAccount();
		
		System.out.println("Balance : "+sav.balance);
		sav.deposit(5000);
		sav.calculateInterest(10000, 5.5);
		
		System.out.println("Over Draft Limit : "+cur.overDraftLimit);
		cur.deposit(5000.00);
		cur.withdraw(12000);
		

	}

}
