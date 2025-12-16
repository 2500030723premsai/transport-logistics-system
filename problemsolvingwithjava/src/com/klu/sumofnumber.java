package com.klu;

import java.util.Scanner;
public class sumofnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        double sum = 0;

        System.out.println("Enter 5 numbers:");
        for (int i = 1; i <= 5; i++) {
            System.out.print("Number " + i + ": ");
            sum += sc.nextDouble();
        }

        double avg = sum / 5;
        System.out.println("Average = " + avg);

  
	}
}
