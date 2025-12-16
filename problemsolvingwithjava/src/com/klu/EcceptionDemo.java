package com.klu;

import java.io.IOException;

public class EcceptionDemo {
	static void method() throws IOException{
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int money=100;
			System.out.println("your total balance is "+money);
			   if (money < 1000) {
	                throw new IOException("Invalid Balance! Minimum balance required is 1000.");
	            }
			
		}catch(Exception e) {
			System.out.println("transaction failed ");
			e.printStackTrace();
		}
		finally {
			System.out.println("returned card");
		}

	}

}
