package org.tnsif.cpg.c2tc.javabasics;

public class TypeCasting {
	public static void main(String[] args) {
		
		//Implicit casting / widening
		//Shopping Cart
		
		int quantity = 3;
		double pricePerItem = 99.50;
		double totalPrice=quantity*pricePerItem;  // int --> double
		
		
		//Expkicit casting / narrowing
		//Discount
		
		double discount = 10.75;
		int roundedDiscount = (int)discount; //  double --> int
		
		double finalAmount = totalPrice-roundedDiscount;
		
		System.out.println("Online Shopping Summary...");
		System.out.println("--------------------------");
		System.out.println("Items bought : "+quantity);
		System.out.println("Price per item : "+pricePerItem);
		System.out.println("Total Price : "+totalPrice);
		System.out.println("Discount : "+discount);
		System.out.println("Total Payable : "+finalAmount);
	}

}
