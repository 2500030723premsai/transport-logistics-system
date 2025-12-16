package skill7;

import java.util.Scanner;

public class SumMagic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new  Scanner (System.in);
	        System.out.println("enter number = ");
	        int n = sc.nextInt();
	        int a[][] = new int[n][n];
	
	        for (int i = 0; i < n; i++)
	            for (int j = 0; j < n; j++)
	                a[i][j] = sc.nextInt();
	
	        int magic = 0;
	        for (int j = 0; j < n; j++) magic += a[0][j];
	
	        boolean ok = true;
	
	        for (int i = 1; i < n; i++) {
	            int sum = 0;
	            for (int j = 0; j < n; j++) sum += a[i][j];
      if (sum != magic) ok = false;
	        }
	
	        for (int j = 0; j < n; j++) {
	            int sum = 0;
	            for (int i = 0; i < n; i++) sum += a[i][j];
	            if (sum != magic) ok = false;
	        }
	
	        int d1 = 0, d2 = 0;
	        for (int i = 0; i < n; i++) {
	            d1 += a[i][i];
	            d2 += a[i][n - 1 - i];
	        }
	
   if (d1 != magic || d2 != magic) ok = false;
	
	        if (ok) System.out.println("Magic Square");
	        else System.out.println("Not Magic Square");
	}

}
