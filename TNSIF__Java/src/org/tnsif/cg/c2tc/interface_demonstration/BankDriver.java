package org.tnsif.cg.c2tc.interface_demonstration;

public class BankDriver {

	public static void main(String[] args) {
		SBI s = new SBI();
		HDFC h = new HDFC();
		
		System.out.println("Available balance : "+s.balance);
		s.deposit(3000);
		s.withDraw(6000);
		s.getInterestRate();
		System.out.println("============================================");
		
		System.out.println("Available balance : "+h.balance);
		h.deposit(4000);
		h.withDraw(15000);
		h.getInterestRate();
		

	}

}
