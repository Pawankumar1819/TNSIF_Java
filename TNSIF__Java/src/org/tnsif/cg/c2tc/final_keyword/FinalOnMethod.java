package org.tnsif.cg.c2tc.final_keyword;

class Bank
{
	final void bankingRules()
	{
		System.out.println("Follow the instructions....");
	}
	
	void interest()
	{
		System.out.println("Interest is 4%");
	}
}

class BOB extends Bank
{
//	void bankingRules()
//	{
//		System.out.println("Change rules -x-");
//	}
	
	void interest()
	{
		System.out.println("Interest is 6%");
	}
}
public class FinalOnMethod {

	public static void main(String[] args) {
		BOB b = new BOB();
		b.bankingRules();
		b.interest();
	}

}
