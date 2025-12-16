package Constractors;
class person{
	int sno;
	String sname;
	public person(){
		System.out.println("default constractors");
		sno=100;
		sname="sita";
		
	}
	public void display() {
		System.out.println("sno is "+sno);
		System.out.println("sname is "+sname);
	}
}

public class PersonDemoClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		person p=new person();
		p.display();
        
	}

}
