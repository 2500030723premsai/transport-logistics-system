package skill2;

import java.util.Scanner;

public class skill3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in); 
		System.out.print("Enter a number (for table you need) : "); 
		int n = sc.nextInt(); 
		System.out.println("\nMultiplication Table of " + n + ":"); 
		for (int i = 1; i <= 10; i++) { 
		System.out.println(n + " × " + i + "  =  " + (n * i)); 
		}
	}

}
