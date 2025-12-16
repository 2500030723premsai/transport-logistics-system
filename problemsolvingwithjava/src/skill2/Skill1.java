package skill2;

import java.util.Scanner;

public class Skill1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in); 
        
        System.out.print("Enter a number: ");       
        
        int n = sc.nextInt(); 
 
        boolean isPrime = true; 
         if (n <= 1) {          
        	 
        	 isPrime = false;   // 0 and 1 are not prime 
        } else { 
           
        	for (int i = 2; i < n; i++) {             
        		if (n % i == 0) {                   
        			isPrime = false;               
        			break; 
        		}
        	}
                } 
        // Output 
        if (isPrime) { 
            System.out.println(n + " is a Prime Number."); 
        } else { 
            System.out.println(n + " is NOT a Prime Number."); 
        } 
    } 
} 


	


