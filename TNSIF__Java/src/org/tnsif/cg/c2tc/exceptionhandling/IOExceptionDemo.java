package org.tnsif.cg.c2tc.exceptionhandling;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class IOExceptionDemo {
	
	public static void main(String[] args) {
//		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//		System.out.println("Enter your name : ");
//		String name = br.readLine();
//		int age = Integer.parseInt(br.readLine());
		
		try {
		BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\dpowe\\Desktop\\Number program.txt"));
		String data = "";
		while((data=br.readLine())!=null)
		{
			System.out.println(data);
		}
		
		}
		catch(FileNotFoundException e)
		{
			System.out.println(e);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
