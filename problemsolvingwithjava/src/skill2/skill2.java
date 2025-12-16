package skill2;

import java.util.Scanner;

public class skill2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in); 
		System.out.print("Enter first number: "); 
		int a = sc.nextInt(); 
		System.out.print("Enter second number: "); 
		int b = sc.nextInt(); 
		int gcd = 1; 
		// ---- GCD USING ITERATIVE METHOD ---- 
		for (int i = 1; i <= a && i <= b; i++) { 
		if (a % i == 0 && b % i == 0) { 
		gcd = i; 
		} 
		
		} 
		// ---- LCM USING FORMULA ---- 
		int lcm = (a * b) / gcd; 
		System.out.println("\n----- RESULT -----"); 
		System.out.println("GCD: " + gcd); 
		System.out.println("LCM: " + lcm); 
		}
	
}

