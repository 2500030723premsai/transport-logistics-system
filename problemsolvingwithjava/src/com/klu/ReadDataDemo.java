package com.klu;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ReadDataDemo {

	public static void main(String[] args) throws NumberFormatException, IOException {
		// TODO Auto-generated method stub
		InputStreamReader isr= new InputStreamReader(System.in);
		BufferedReader br= new BufferedReader(isr);
		System.out.println("enter the number");
		String no=br.readLine();
		System.out.println(no);
		System.out.println("enter the number");
		Float num=Float.parseFloat(br.readLine());
		
		

	}

}
