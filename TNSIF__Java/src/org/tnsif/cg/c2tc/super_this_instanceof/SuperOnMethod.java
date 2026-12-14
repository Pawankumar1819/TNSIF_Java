package org.tnsif.cg.c2tc.super_this_instanceof;


class Patient1
{
	String patientId = "P201";
	String name = "Roger";
	
	void showBill()
	{
		System.out.println("Patient ID : "+patientId);
		System.out.println("Patient Name : "+name);
	}
}

class InsuredPatient1 extends Patient1
{
	String insuranceCompany = "Star health";
	
	void showBill()
	{
		super.showBill();
		System.out.println("Insurance Name : "+insuranceCompany);
	}
}

public class SuperOnMethod {

	public static void main(String[] args) {
		InsuredPatient1 ins=new InsuredPatient1();
		ins.showBill();

	}

}
