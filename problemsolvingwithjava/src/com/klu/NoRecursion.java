package com.klu;

public class NoRecursion {
	
	static long Factorial(int num) { 
		long fact=1;
		while(num>0) {
			fact*=num;
			num--;
			
		}
		return fact;	
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
    System.out.println("factorial of given number is :");
    System.out.println(NoRecursion.Factorial(5)) ;
	}

}
