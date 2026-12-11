package org.tnsif.cg.c2tc.Oops;


class BankAccount1
{
	double balance=10000.00;
	
	void deposit(double amount)
	{
		if(amount > 10)
		{
			balance+=amount;
			System.out.println("The updated balance after deposit is : "+balance);
		}
		else
		{
			System.out.println("Invalid deposit amount.");
		}
	}
	
	void withdraw(double amount)
	{
		if(amount>=100 && amount <=5000)
		{
			balance=balance-amount;
			System.out.println("The total balance after withdraw is : "+balance);
		}
	}
	
}

class Loan extends BankAccount1
{
	double calculateRateOfInterest(double loanAmount,double rate)
	{
		return loanAmount*rate/100;
	}
}

class HomeLoan extends Loan
{
	void calculateTotal(double loanAmount,double rate)
	{
		double totalAmount=loanAmount+calculateRateOfInterest(loanAmount,rate);
		System.out.println("The Loan Amount is : "+loanAmount);
		System.out.println("The interest amount is : "+rate);
		System.out.println("The total loan amount is : "+totalAmount);
	}
}

 
public class MultiLevelInheritance {

	public static void main(String[] args) {
		HomeLoan h1 = new HomeLoan();
		System.out.println(h1.balance);
		h1.deposit(5000);
		h1.withdraw(1200);
		h1.calculateRateOfInterest(100000, 8.5);
		h1.calculateTotal(100000, 8.5);

	}

}
