package skill4;

import java.util.Scanner;
public class skill1 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in); 
        // Input array size 
        System.out.print("Enter size of array: "); 
        int n = sc.nextInt(); 
        int[] arr = new int[n]; 
        // Input array elements 
        System.out.println("Enter array elements:"); 
        for (int i = 0; i < n; i++) { 
            arr[i] = sc.nextInt(); 
        } 
        System.out.print("Enter value of K: "); 
        int k = sc.nextInt(); 
        System.out.println("\nPairs with sum " + k + ":"); 
        boolean found = false;  
        for (int i = 0; i < n; i++) { 
            for (int j = i + 1; j < n; j++) { 
                if (arr[i] + arr[j] == k) { 
                    System.out.println(arr[i] + " + " + arr[j] + " = " + k); 
                    found = true; 
                } 
            } 
        } 
        if (!found) { 
            System.out.println("No pairs found."); 
        }
	}

}
