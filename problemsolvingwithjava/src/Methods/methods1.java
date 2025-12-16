package Methods;
// this method is with parameters and with return value 
import java.util.Scanner;
public class methods1 {
	static int  myMethod(int n) {
		
		return 2025-n;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
	 System.out.println("enter your birth year ");
		int age=sc.nextInt();
		 int result=myMethod(age);

		System.out.println( "your age :" +result);

	}

}
