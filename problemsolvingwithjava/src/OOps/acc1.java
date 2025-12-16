package OOps;

import java.util.Scanner;

class Bank{
	
	int accno;
	String accholdername;
	double Balance;
	void input() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the account number");
		accno=sc.nextInt();
		System.out.println("enter the account holdername");
		accholdername=sc.next();
		System.out.println("enter the balance");
		Balance=sc.nextDouble();
	}
	void output() {
		System.out.println("account number :  " +accno);
		System.out.println("account holder name :"+accholdername);
		System.out.println("Balance"+Balance);
	}
	void deposite(double amount) {
		Balance+=amount;
		System.out.println(amount+"deposited.new Balance"+Balance);
	} 
	void withdraw(double amount) {
		if(amount<=Balance) {
			Balance-=amount;
			
			System.out.println(amount+"withdraw.new Balance"+Balance);
			
		}else {
			System.out.println("insuficiant Balance");
		}
		}
	void display_to_clerk() {
		System.out.println("accoount no."+accno+", accounthodler name is "+accholdername+", Balance"+Balance); 
	}
}

public class acc1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bank acc1=new Bank();
		acc1.input();
		acc1.output();
		acc1.display_to_clerk();
		acc1.deposite(1500);
		acc1.withdraw(2000);
		acc1.withdraw(6000);

	}
	
}
