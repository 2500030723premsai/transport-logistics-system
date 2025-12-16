package OOps;

import java.util.Scanner;

class employee{
	int employeeid;
	String employeename;
	double salary;
  double salaryperyear;
	void input(){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the employee Id");
		employeeid=sc.nextInt();
		System.out.println("enter the employeename");
		employeename=sc.next();
		System.out.println("enter the salary");
		salary=sc.nextDouble();
		 salaryperyear=salary*12;
		
	}
	void output() {
	System.out.println("employee id : "+employeeid);
	System.out.println("employee name : "+employeename);
	System.out.println("salary per Month:"+salary);
	System.out.println("salary per year :"+ salaryperyear);
		
	}
	
}

public class EmployeeId {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		employee detiles=new employee();
		detiles.input();
		detiles.output();
		
	}

}
