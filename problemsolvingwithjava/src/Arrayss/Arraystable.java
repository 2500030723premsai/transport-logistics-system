package Arrayss;

import java.util.Scanner;

public class Arraystable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int t;
		int x[]=new int [10];
		System.out.println("enter the number");
		t=sc.nextInt();
		for(int i=0;i<10;i++) {
			x[i]=(i+1)*t;
		} 
		System.out.println("\nResults:");
		for (int j=0;j<10;j++) {
			System.out.println(t+"x"+(j+1)+"="+x[j]);
			
		}
	}

}
