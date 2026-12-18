package org.tnsif.cg.c2tc.static_keyword;

class LudoApp
{
	static int maxPlayers;
	static int tokenPerPlayer;
	String name;
	static
	{
		maxPlayers=4;
		tokenPerPlayer=4;
		System.out.println("Static block : Ludo rules loaded..");
		System.out.println("==================================");
	}
	
	LudoApp(String name){
		this.name=name;
	}
	
	void display()
	{
		System.out.println("Max Players : "+maxPlayers+" | "+"Tokens : "+tokenPerPlayer);
		System.out.println("Player name : "+name);
		System.out.println("...........................");
	}
}
public class StaticBlock {
	
	
	public static void main(String[] args) {
		LudoApp l1 = new LudoApp("Sasuke");
		LudoApp l2 = new LudoApp("Sakura");
		
		l1.display();
		l2.display();
	}
}
