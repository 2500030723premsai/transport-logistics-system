package Constractors;

public class overloading {
	String name;
	int age;
	int year;
	overloading(){
		name="Unknown";
		age=0;
		year=0;
		
	}
	overloading(String n,int a){
       name=n;
       age=a;
       
	}
	overloading(String n,int a,int y){
		name=n;
		age=a;
		year=y;
		
	}
	void display() {
		System.out.println("name : " +name+  "age: " +age+ " year : "  +year);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		overloading ol=new overloading();
		overloading ol1=new overloading("manoj",34);
		overloading ol2=new overloading("prem",88,1997);
		ol.display();
		ol1.display();
		ol2.display();
	}

}
