package org.tnsif.cg.c2tc.Oops;


class BankAccount
{
	double balance=10000.00;
	long accNo;
	String accHolderName;
	
	void deposit(double amount)
	{
		if(amount > 10)
		{
			balance+=amount;
			System.out.println("Deposit Amount : "+amount);
			System.out.println("Total Balance : "+balance);
		}
		else
		{
			System.out.println("Invalid deposit amount.Try larger amount..");
		}
	}
	
	void withdraw(double amount)
	{
		if(amount>0 && amount<=2000)
		{
			balance-=amount;
			System.out.println("Withdraw amount : "+amount);
			System.out.println("Total balance : "+balance);
		}
	}
	
}

class SavingsAccount extends BankAccount
{
	void calculateInterest()
	{
		double rate=5.0;
		double interest=balance*rate/100;
		balance+=interest;
		System.out.println("Interest amount : "+interest);
		System.out.println("Total balance : "+balance);
	}
}

public class SingleLevelInheritance {

	public static void main(String[] args) {
		SavingsAccount s1 = new SavingsAccount();
		s1.accHolderName="PawanKumar";
		s1.accNo=510000926532l;
		System.out.println("Bank Of Baroda");
		System.out.println("Account Details..");
		System.out.println("=========================");
		System.out.println("Account Holder Name : "+s1.accHolderName);
		System.out.println("Account N0. : "+s1.accNo);
		s1.deposit(3000);
		s1.withdraw(1900);
		s1.calculateInterest();

	}

}
