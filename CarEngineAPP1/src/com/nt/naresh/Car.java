package com.nt.naresh;

public class Car extends Engine{
	
	public void drive() {
		//in two ways car class can call engine class
		//Inhertence and composition
		int status=super.start();
		
		if(status>=1) {
			System.out.println("journey started...");
		}
		else {
			System.out.println("engine failed..");
		}
		
	}

}
