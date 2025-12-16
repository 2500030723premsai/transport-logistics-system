package Loops;

import java.util.Scanner;

public class GradeCalculator {
	public static void main(String[]args ) {
		
		Scanner sc = new Scanner(System.in);
	 System.out.println("enter the value");
	 int n= sc.nextInt();
	 if(n>=80 && n<=90 ) {
		 System.out.println("the grade is A");
		 
	 } else {
		 if(n>=70 && n<=80) {
			 System.out.println("the grade is B");
		 }
	 }
		
		
		
	}

}
