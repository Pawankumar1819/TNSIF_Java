package org.tnsif.cg.c2tc.userDefinedInput;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferReaderClass {
	
	public static void main(String[] args) throws IOException {
//		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//		System.out.println("Enter your name : ");
//		String name = br.readLine();
//		int age = Integer.parseInt(br.readLine());
		
		BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\dpowe\\Desktop\\Number programs.txt"));
		String data = "";
		while((data=br.readLine())!=null)
		{
			System.out.println(data);
		}
		br.close();
	}
}
