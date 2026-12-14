package org.tnsif.cg.c2tc.super_this_instanceof;

class PaymentMethod
{
	void makePayment()
	{
		System.out.println("Payment process....");
	}
}

class CreditCard extends PaymentMethod
{
	void swipeCard()
	{
		System.out.println("PineLabs  :  Swipe the card to make the payment..");
	}
}

class UPI extends PaymentMethod
{
	void scanQr()
	{
		System.out.println("Scan QR to make the payment.");
	}
}

public class InstanceOf2 {

	public static void main(String[] args) {
		PaymentMethod pay = new PaymentMethod();
		pay = new CreditCard();
		
		if(pay instanceof CreditCard)
		{
			CreditCard cc = (CreditCard)pay;
			cc.swipeCard();
		}
		else if(pay instanceof UPI)
		{
			UPI up = (UPI)pay;
			up.scanQr();
		}
		else
		{
			System.out.println("Cash Payment..");
		}
		

	}

}
