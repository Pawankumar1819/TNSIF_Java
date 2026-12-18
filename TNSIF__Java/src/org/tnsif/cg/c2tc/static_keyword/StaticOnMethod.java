package org.tnsif.cg.c2tc.static_keyword;

class BillUtil
{
	static double calculateGST(double amount, double gstPercent)
	{
		return amount*gstPercent/100;
	}
	static double getTotal(double amount,double gstPercent)
	{
		return amount+calculateGST(amount,gstPercent);
	}
}
public class StaticOnMethod {

	public static void main(String[] args) {
		
		System.out.println("Item 1 GST : "+BillUtil.getTotal(1000, 7.5));
		System.out.println("Item 2 GST : "+BillUtil.getTotal(2000, 8.8));
		System.out.println("Total GST : "+BillUtil.calculateGST(1000, 7.5));

	}

}
