package org.tnsif.cg.c2tc.super_this_instanceof;

class Patient
{
	double consultationFee=500.00;
}

class InsuredPatient extends Patient
{
	double consultationFee=100.00;
	void showFee()
	{
		System.out.println("Fee with insurance : "+consultationFee);
		System.out.println("NormalFee : "+super.consultationFee);
	}
}


public class SuperKeyword {

	public static void main(String[] args) {
		InsuredPatient p1 = new InsuredPatient();
		p1.showFee();

	}

}
