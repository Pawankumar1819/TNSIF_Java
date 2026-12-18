package org.tnsif.cg.c2tc.wrapper_class;

public class AutoBoxing {
	public static void main(String[] args) {
		int quantity=10;
		
		//AutoBoxing
		
		Integer foodquantity = quantity;
		System.out.println(quantity);
		System.out.println(foodquantity instanceof Integer);
		
		//Auto unboxing
		
		int finalquantity = Integer.valueOf(quantity);
		System.out.println(finalquantity);
	}
}
