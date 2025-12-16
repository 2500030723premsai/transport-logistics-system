package Loops;

import java.util.Scanner;

public class reverseofanumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int number= sc.nextInt();
		int reversed=0;

		while(number!=0) {
			
			int digit= number%10;
			reversed=reversed*10+digit;
			number/=10;
		}
			System.out.println("reversed number"+reversed);
		
			sc.close();
		 
			}
		 
		}

	


