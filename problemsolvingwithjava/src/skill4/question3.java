package skill4;

import java.util.Scanner;

public class question3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   Scanner sc = new Scanner(System.in); 
		   
	        System.out.print("Enter number of students: "); 
	        int n = sc.nextInt(); 
	 
	        int[] marks = new int[n]; 
	 
	        System.out.println("Enter marks of " + n + " students:"); 
	        for (int i = 0; i < n; i++) { 
	            marks[i] = sc.nextInt(); 
	        } 
	 
	        // ---- Calculate Average ---- 
	        int sum = 0; 
	        for (int i = 0; i < n; i++) { 
	            sum += marks[i]; 
	        } 
	 
	        double avg = (double) sum / n; 
	 
	        System.out.println("\nAverage Marks = " + avg);  
	        for (int i = 0; i < n - 1; i++) { 
	            for (int j = i + 1; j < n; j++) { 
	                if (marks[i] < marks[j]) { 
	                    int temp = marks[i]; 
	                    marks[i] = marks[j]; 
	                    marks[j] = temp; 
	                } 
	            } 
	        } 
	 
	        System.out.println("\nTop 3 Marks:"); 
	        for (int i = 0; i < Math.min(3, n); i++) { 
	            System.out.println((i + 1) + ". " + marks[i]); 
	        }

	}

}
