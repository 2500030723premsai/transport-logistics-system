package Arrayss;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Array2 {

	public static void main(String[] args) throws NumberFormatException, IOException {

		// TODO Auto-generated method stub
			  InputStreamReader isr=new InputStreamReader(System.in);
			  BufferedReader br=new BufferedReader(isr);
			  
			  
			  System.out.println("enter total values");
			  
			  int n = 0;
			try {
				n = Integer.parseInt(br.readLine());
			} catch (NumberFormatException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			  
			  int arr[]=new int[n];
			  
			  //read values into array
			  for(int i=0;i<n;i++)
			  {
			    System.out.println("enter int:");
			    try {
					arr[i]=Integer.parseInt(br.readLine());
				} catch (NumberFormatException | IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			    
			  }
			  
			  
			  
			  //use bubble sort algorithm
			  int limit=n-1; //elements 0 to n-1
			  //if it is true swapping to be done
			  
			  boolean flag=false;

			  int temp;
			  
			  for(int i=0;i<limit;i++)
			  {
			   for(int j=0;j<limit-i;j++)
			   {
			    //if first ele is bigger than secondone
			    // than swap
			    if(arr[j]>arr[j+1])
			    {
			     temp=arr[j];
			     arr[j]=arr[j+1];
			     arr[j+1]=temp;
			     flag=true;// swapping is done
			    }
			   }
			   
			   if(flag==false)
			    break;//no swapping is done
			   else
			    flag=false;
			  }
			  
			  //display all the sorted values
			  System.out.println(" the sorted order is");
			  for(int i=0;i<n;i++)
			   System.out.print(arr[i]+"\t");  
			 }

			}
