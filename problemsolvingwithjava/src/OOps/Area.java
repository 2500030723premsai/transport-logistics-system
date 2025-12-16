package OOps;

import java.util.Scanner;

class rectangle{
     int lenght;
     int width;
    int area;
    
  
void input() {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the lenght");
	lenght=sc.nextInt();
	System.out.println("enter the width");
	width=sc.nextInt();
	area=lenght*width;
	
            } 
void output() {
	System.out.println("area :"+area);
	
}
   }
public class Area {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		rectangle area=new rectangle();
		area.input();
		area.output();

	  }
}

 
