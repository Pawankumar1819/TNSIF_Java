package org.tnsif.cpg.c2tc.javabasics;

import java.util.Arrays;

public class DataTypeDemo {

	public static void main(String[] args) {
		
		// Primitive Datatypes
		int orderId=101;
		double price = 299.99;
		boolean  isDelivered = true;
		char rate = 'A';
		float deliveryDistance = 5.3f;
		long deliveryBoyNumber = 987654321;
		byte deliverTime = 13;
		short restaurentId = 12;
		
		// Non-primitive datatypes
		String customerName = "Ravana";
		String[] foodItems = {"Biryani","Egg rice","Burger"};
		
		
		System.out.println("Order Summary...:");
		System.out.println("Customer Name: "+customerName);
		System.out.println("Order ID : "+orderId);
		System.out.println("Restaurent ID : "+restaurentId);
		System.out.println("Delivery Boy Contact : "+deliveryBoyNumber);
		System.out.println("Food Items : "); 
			for(String s : foodItems)
			{
				System.out.println("   -"+s);
			}
		System.out.println("Total Price : "+price);
		System.out.println("Distance : "+deliveryDistance);
		System.out.println("Food Delivered : "+isDelivered);
	}

}
