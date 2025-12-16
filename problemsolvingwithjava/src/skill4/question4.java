package skill4;

import java.util.Scanner;

public class question4 {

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
	 
	        int maxSoFar = arr[0]; 
	        int currentSum = arr[0]; 
	 
	        for (int i = 1; i < n; i++) { 
	            // Either extend the current subarray OR start fresh 
	            currentSum = Math.max(arr[i], currentSum + arr[i]); 
	 
	            // Update global maximum 
	            maxSoFar = Math.max(maxSoFar, currentSum); 
	        } 
	 
	System.out.println("\nMaximum Subarray Sum = " + maxSoFar); 

	}

}
