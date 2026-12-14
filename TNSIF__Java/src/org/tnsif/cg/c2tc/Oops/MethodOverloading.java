package org.tnsif.cg.c2tc.Oops;

class ShoppingBill
{
	double calculateBill(double price)
	{
		return price;
	}
	double calculateBill(double price, int quantity)
	{
		return price*quantity;
	}
	double calculateBill(double price, int quantity, double discount)
	{
		return price*quantity-discount;
	}
}
public class MethodOverloading {

	public static void main(String[] args) {
		ShoppingBill sb = new ShoppingBill();
		System.out.println("My Mart 😎");
		System.out.println("============================================");
		System.out.println("The price is : "+sb.calculateBill(500.98));
		System.out.println("The total price is : "+sb.calculateBill(500.98, 14));
		System.out.println("The price after discount : "+sb.calculateBill(500.98, 14, 228.98));

	}

}
