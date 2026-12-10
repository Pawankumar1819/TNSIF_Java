package org.tnsif.cg.c2tc.Oops;

abstract class ATM{
	
	void welcomeMessage()
	{
		System.out.println("Welcome to ATM");
	}
	
	abstract void insertcard();
	abstract void enterPin();
	abstract void withDraw();
	abstract void checkBalance();
}

class SBI extends ATM
{
	double balance=1233456.00;
	double withdraw=23455.00;
	@Override
	void insertcard()
	{
		System.out.println("Card Inserted Successfully..");
	}
	
	@Override
	void enterPin()
	{
		System.out.println("PIN : ****");
	}
	
	@Override
	void withDraw()
	{
		System.out.println("Enter the amount to be withdrawn : "+withdraw);
	}
	
	@Override
	void checkBalance()
	{
		System.out.println("Balance : "+balance);
	}

	
}
public class AbstractionDriver extends SBI{
	
	public static void main(String[] args) {
		
		SBI atm = new SBI();
		atm.welcomeMessage();
		System.out.println("----------------------");
		atm.insertcard();
		System.out.println("----------------------");

		atm.enterPin();
		atm.checkBalance();
		atm.withDraw();
		
		
	}

}
