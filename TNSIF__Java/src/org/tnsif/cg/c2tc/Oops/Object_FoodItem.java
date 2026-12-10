package org.tnsif.cg.c2tc.Oops;

public class Object_FoodItem {

	String name;
	double price;
	String hotel;
	
	void displayDetails()
	{
		System.out.println("Food Name : "+name);
		System.out.println("Price : "+price);
		System.out.println("Food category : "+hotel);
		System.out.println("--------------------------");
	}
	public static void main(String[] args) {
		
		System.out.println("Order List : ");
		System.out.println("------------------------------");
		Object_FoodItem item1 = new Object_FoodItem();
		item1.name ="Biryani";
		item1.price = 299.54;
		item1.hotel = "Nandhana Palace";
		
		Object_FoodItem item2 = new Object_FoodItem();
		item2.name = "Italian Pizza";
		item2.price = 499.00;
		item2.hotel = "Wood Pizzaaa";
		
		Object_FoodItem item3 = new Object_FoodItem();
		item3.name = "Red Shenga";
		item3.price = 20.00;
		item3.hotel = "D-mart";
		
		item1.displayDetails();
		item2.displayDetails();
		item3.displayDetails();
	}
	
	
	
	
}
