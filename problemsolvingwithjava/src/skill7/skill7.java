package skill7;

import java.util.Scanner;

public class skill7 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int a[][] = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        int maxRowSum = Integer.MIN_VALUE, rIndex = 0;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = 0; j < m; j++) {
            	sum += a[i][j];
            if (sum > maxRowSum) 
                maxRowSum = sum;
                rIndex = i;
            }
    }

        int maxColSum = Integer.MIN_VALUE, cIndex = 0;
        for (int j = 0; j < m; j++) {
            int sum = 0;
            for (int i = 0; i < n; i++) 
            	sum += a[i][j];
            if (sum > maxColSum) {
                maxColSum = sum;
                cIndex = j;
            }
        }

        System.out.println("Largest Row Index: " +rIndex+ " Sum: " + maxRowSum);
        System.out.println("Largest Column Index: " + cIndex + " Sum: " +maxColSum);
}
}
