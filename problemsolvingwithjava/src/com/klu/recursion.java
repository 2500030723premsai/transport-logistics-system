package com.klu;

import java.util.Scanner;

public class recursion {
  static long  factorial(int n) {
	  long result;
	  if(n==1) {
		  
		    return 1;
	  }else { 
		  result=factorial(n-1)*n;
		  return result;
	  } 
  }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter the number");
		 int n;
		  n=sc.nextInt();
 System.out.println("Factorial of given number : " +recursion.factorial(n));
 
	}
	
}
