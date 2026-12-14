package org.tnsif.cg.c2tc.super_this_instanceof;


class Patient2
{
	String patientId;
	String name;
	
	Patient2(String patientId,String name)
	{
		this.patientId=patientId;
		this.name=name;
	}
}

class InsuredPatient2 extends Patient2
{
	double billAmount;

	public InsuredPatient2(String patientId, String name, double billAmount) {
		super(patientId, name);
		this.billAmount = billAmount;
	}
	
	void showDetails()
	{
		System.out.println("PatientId : "+patientId);
		System.out.println("Patient Name : "+name);
		System.out.println("Total Bill : "+billAmount);
	}
	
}

public class SuperOnConstructor {

	public static void main(String[] args) {
		InsuredPatient2 ins2=new InsuredPatient2("P222","Progastus",300.00);
		ins2.showDetails();

	}

}
