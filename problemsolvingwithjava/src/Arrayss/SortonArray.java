package Arrayss;
import java.util.Scanner;
public class SortonArray {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value");
		 int n=sc.nextInt();
		 int arr[]=new int[n];
		 for(int i=0;i<n;i++) {
			 System.out.println("enter int : ");
			 arr[i]=sc.nextInt();
		 } 
		 int limit=n-1;
		  boolean flag=false;
		  int temp;
		  for(int i=0;i<limit;i++) {
			for(int j=0;j<limit-i;j++) {
				if(arr[j]>arr[j+1]) {
				 temp=arr[i];
				 arr[i]=arr[j+1];
				 arr[j+1]=temp;
				 flag=true;
			}
			}
			  if(flag==false) 
				    break;
				    flag=false;	  
		  }
			System.out.println("the sorted order: ");
			for( int  i=0;i<n;i++) 
				System.out.println(arr[i]+"\t");	
	}
}

