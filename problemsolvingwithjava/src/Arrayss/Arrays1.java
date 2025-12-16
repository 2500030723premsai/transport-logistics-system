package Arrayss;

public class Arrays1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int arr1[]= {11,40,20,60,50,70};
        for(int i=0;i<5;i++) {
        for(int j=0;j<i;j++) {
        	if(arr1[j]>arr1[j+1]) {
        		int temp=arr1[j];
        		arr1[j]=arr1[j+1];
        		arr1[j+1]=temp;

        	
        	
        	}
        }      	 	
     }
        System.out.println("sorted array:");
        for(int num:arr1) {
        	System.out.println(num+" ");
        }   
	}
}
