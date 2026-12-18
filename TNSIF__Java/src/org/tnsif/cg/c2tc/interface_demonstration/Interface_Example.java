package org.tnsif.cg.c2tc.interface_demonstration;

interface Father
{
	int acres=15;
	void property();
}

interface Mother
{
	String gold="100g";
	void jewellery();
}

class Son implements Father,Mother
{
	public void property()
	{
		System.out.println("Father's property : "+acres+"acres");
	}
	
	public void jewellery()
	{
		System.out.println("Mother's jewellery : "+gold);
	}
}
public class Interface_Example {

	public static void main(String[] args) {
		Son s = new Son();
		s.property();
		s.jewellery();

	}

}
