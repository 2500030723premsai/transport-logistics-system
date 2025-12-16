package Arrayss;

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class AssendingandDessendingoreder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the elements");
   int n=sc.nextInt();
   Integer arr[]=new Integer[n];
   for(int i=0;i<n;i++) {
	   arr[i]=sc.nextInt();
	   
   } 
 
   Arrays.sort(arr,Collections.reverseOrder());
   System.out.println("Dessending Order");
   for(int i=0;i<n;i++) {
	   System.out.println(arr[i]+" ");
   }
  
	   System.out.println("second samallest: " +arr[n-2]);

	   System.out.println("second largest :"+arr[1]);
	   

		   
	   }
   }
   
	   
	


