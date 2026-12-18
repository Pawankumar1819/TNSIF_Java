package org.tnsif.cg.c2tc.final_keyword;

final class Car
{
	void engine()
	{
		System.out.println("Car is either diesel engine or petrol engine..");
	}
}

class Benz 
{
	void engine()
	{
		System.out.println("Benz is a diesel type car..");
	}
}
public class FinalOnClass {

	public static void main(String[] args) {
		Car c = new Car();
		Benz b = new Benz();
		
		c.engine();
		b.engine();

	}

}
