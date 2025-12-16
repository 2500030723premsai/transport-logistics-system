package Methods;


// this method is without parameters and with return values  
import java.util.Scanner;

public class methods2 {
  static String name() {
 Scanner sc=new Scanner(System.in);
		String fruit;
		System.out.println("enter your fruit name:");
		fruit=sc.next();
	  return "your fruit name :" +fruit; 
  }
  

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		String result= name();
		System.out.println(result);
	}

}
