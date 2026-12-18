package org.tnsif.cg.c2tc.multiple_inherit;

interface BankAccount
{
	default void transactionDetails()
	{
		System.out.println("Bank Account Details");
	}
}
interface UPIPayment
{
	default void transactionDetails()
	{
		System.out.println("UPI Payment Details");
	}
}
class PhonePe implements BankAccount,UPIPayment
{

	@Override
	public void transactionDetails() {
		System.out.println("PhonePee Transaction Details");
		
		BankAccount.super.transactionDetails();
		UPIPayment.super.transactionDetails();
	}
	
}

public class MultipleInterfaceDemo2 {

	public static void main(String[] args) {
		PhonePe pe=new PhonePe();
		pe.transactionDetails();

	}

}