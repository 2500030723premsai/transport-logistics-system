package Methods;

import java.util.Scanner;

// with parameters and without return value

public class calculation {
	static void multiple(int a,int b) {
		int sum=a*b;
		System.out.println("the result:" +sum);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the numbers");
		int num1;
		num1=sc.nextInt();
		int num2;
		num2=sc.nextInt();
		
	  multiple(num1,num2);

	}

}
