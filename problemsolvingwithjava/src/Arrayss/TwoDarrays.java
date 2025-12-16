package Arrayss;

import java.util.Scanner;

public class TwoDarrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
    System.out.println("enter the rows");
    int r=sc.nextInt();
    System.out.println("enter the colunms");
    int c=sc.nextInt();
    int arr[][]=new int[r][c];
    for(int i=0;i<r;i++) 
    	for(int j=0;j<c;j++) 
    		arr[i][j]=sc.nextInt();
	System.out.println("the matrix formed by given numbers is ");
    for(int i=0;i<r;i++)
    	for(int j=0;j<c;j++)
    		System.out.print(arr[i][j] +"\t");
    	System.out.println();
		System.out.println(" transpose of the matrix formed by given numbers is ");

    	for(int i=0;i<c;i++) {
    		for(int j=0;j<r;j++) {
    			System.out.print(arr[j][i] +"\t");
    			System.out.println();
    			
    			
    		}
    	}
    
    
	 
	
	
	
	
	
	} 

}
