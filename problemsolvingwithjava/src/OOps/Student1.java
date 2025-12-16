package OOps;

import java.util.Scanner;

class StudentDemo{
	int sno;
	String sname;
	void input(){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the sno");
		sno=sc.nextInt();
		System.out.println("enter the sname");
		sname=sc.next();
		
	}
	
	void output() {
		System.out.println("sno is "+sno);
		System.out.println("sname is"+sname);
	}
}

public class Student1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentDemo Premsai=new StudentDemo();
		Premsai.input();
		Premsai.output();

	}

}
