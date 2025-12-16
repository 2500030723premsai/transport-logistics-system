package Arrayss;

import java.util.Scanner;

public class ArraysDemo {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int x []=new int[10];
		int i;
		
			System.out.println("enter the  number");
		
		
		for ( i=0; i<10;i++) {
			x[i]=sc.nextInt();
			x[i]=x[i] * 2;
		}
		
		for ( i=0; i<10;i++) {
			System.out.println(x[i]);
		}
		

	}

}
