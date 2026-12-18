package org.tnsif.cg.c2tc.functionalinterface;

@FunctionalInterface
interface Notification{
	void notifyUser(String message);
}

class EmailNotification implements Notification
{

	@Override
	public void notifyUser(String message) {
		System.out.println("✉️ New Email from xyz.."+message);
		System.out.println("----------------------------------------------------");
		
	}
	
}

class SMSNotification implements Notification
{

	@Override
	public void notifyUser(String message) {
		System.out.println("💬 New message : "+message);
		System.out.println("----------------------------------------------------");
	}
	
}
public class FunctionalInterfaceDriver {
	
	public static void main(String[] args) {
		EmailNotification em = new EmailNotification();
		SMSNotification  sn = new SMSNotification();
		
		em.notifyUser("Meeting allocated at 10 am.");
		sn.notifyUser("BOBJX.. Your account is credited with 10000.00/-");
	}
	
	
	
}
