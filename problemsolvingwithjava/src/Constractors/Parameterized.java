package Constractors;

public class Parameterized {
	String brand;
	int year;

    Parameterized(String b, int y) {
        brand = b;
        year = y;
    } 
    void display() {
    	System.out.println("brand : "+brand);
    	System.out.println("year : "+year);
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
  Parameterized p1=new Parameterized("Honda",1991);
  p1.display();
	}

}
