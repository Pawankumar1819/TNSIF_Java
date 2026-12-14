package org.tnsif.cg.c2tc.Oops;


class Bank
{
	void loanInterestRate()
	{
		System.out.println("The General rate of interest..");
		System.out.println("===============================");
	}
}

class HDFC extends Bank
{
	void loanInterestRate()
	{
		System.out.println("The HDFC rate of interest is : 7.7%");
	}
}

class Baroda extends Bank
{
	void loanInterestRate()
	{
		System.out.println("The Baroda rate of interest is : 7.4%");
	}
}

public class MethodOverriding {

	public static void main(String[] args) {
		Bank b1=new Bank();
		b1.loanInterestRate();
		Bank h1=new HDFC();
		h1.loanInterestRate();
		Bank s1 = new Baroda();
		s1.loanInterestRate();
		HDFC h2=new HDFC();
		
		System.out.println("---------------------");
		System.out.println(b1 instanceof Bank);
		System.out.println(h1 instanceof HDFC);
		System.out.println(s1 instanceof Baroda);
		System.out.println(h2 instanceof Bank);

	}

}
