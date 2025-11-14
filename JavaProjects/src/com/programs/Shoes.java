package com.programs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Shoes {
	
	public static void main(String args[]) throws IOException {
		InputStreamReader isr=new InputStreamReader(System.in);
		BufferedReader br=new BufferedReader(isr);
		String st=br.readLine();
		
		double basicSalary = Double.parseDouble ( st );
		double pf = basicSalary * 12 / 100;

		System.out.println(pf);		
		
		


	}
	

}

