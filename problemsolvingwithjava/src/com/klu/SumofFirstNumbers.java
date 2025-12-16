package com.klu;

import java.util.Scanner;

public class SumofFirstNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          Scanner sc=new Scanner(System.in);
          System.out.println("Enter The Number");
          int n;
          n=sc.nextInt();
          int sum=0;
          for (int i=0;i<=n;i++) {
        	  sum=sum+i;
        	  
        	  
          }
          System.out.println("sum of first " +n+ " numbers :" +sum);
	}

}
