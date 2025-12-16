package Methods;

import java.util.Scanner;

// this method is with parameter and without return value

public class methods3 {
	static void division(int a, int b) {
		int answer=a/b;
	}

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int num1;
	System.out.println("enter the number ");
     num1=sc.nextInt();
     int num2;
     System.out.println("enter the number");
     num2=sc.nextInt();
      int result=num1/num2;
      
	}

}
