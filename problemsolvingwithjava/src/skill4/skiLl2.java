package skill4;

import java.util.Scanner;

public class skiLl2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner sc = new Scanner(System.in); 
		  
	        System.out.print("Enter size of array: "); 
	        int n = sc.nextInt(); 
	 
	        int[] arr = new int[n]; 
	 
	        System.out.println("Enter array elements:"); 
	        for (int i = 0; i < n; i++) { 
	            arr[i] = sc.nextInt(); 
	        } 
	 
	        // ---- Reverse using single loop ---- 
	        for (int i = 0; i < n / 2; i++) { 
	            int temp = arr[i]; 
	            arr[i] = arr[n - 1 - i]; 
	            arr[n - 1 - i] = temp; 
	        } 
	 
	        // Print reversed array 
	        System.out.println("\nReversed Array:"); 
	        for (int x : arr) { 
	System.out.print(x + " "); 
	
	}
	}

}
