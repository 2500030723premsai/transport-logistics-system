package Loops;

import java.util.Scanner;

public class Dowhile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the value of n");
	int n=sc.nextInt();
	int i=1;
	do {
		System.out.println("count"+i);
		i++; 
	}while(i<=n);
	
	}
	}


