package org.tnsif.cg.c2tc.Oops;

class FreeFire
{
	long playerId;
	String name;
	int level;
	int likes;
	
	FreeFire(long playerId,String name,int level,int likes)
	{
		this.playerId=playerId;
		this.name=name;
		this.level=level;
		this.likes=likes;
	}
	
	void displayPlayer()
	{
		System.out.println("Player Profile...");
		System.out.println("=========================");
		System.out.println("PlayerID : "+playerId);
		System.out.println("Playername : "+name);
		System.out.println("Player Level : "+level);
		System.out.println("Total likes : "+likes);
	}
}


public class ConstructorDriver {
 
	public static void main(String[] args) {
		FreeFire ff = new FreeFire(67432576,"FLAME",71,7554);
		
		ff.displayPlayer();
		
}
	
}
