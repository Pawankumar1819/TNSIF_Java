package org.tnsif.cg.c2tc.interface_demonstration;

public interface Bank {
	void deposit(double amount);
	void withDraw(double amount);
	double getInterestRate();
}
