package Loops;
import java.util.Scanner;
public class evennumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("enter the number");
int n= sc.nextInt();
int i;
int evensum=0;
for(i=1;i<=n;i++) {
	if(i%2==0) {
		evensum+=i;
	}
	}

		System.out.println("even number"+evensum);
		
	
	}

}
