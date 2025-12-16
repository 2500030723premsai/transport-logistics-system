package com.klu;
interface inner{
	
	 void display(int i,int j);
	
}
public class interfaceDemo1 {

	public static void main(String[] args) {
		
		inner in=new inner() {

			@Override
			public void display(int i, int j) {
				// TODO Auto-generated method stub
				System.out.println("addition of two numbers :"+(i+j));
				if(+(i+j)>50) {
					System.out.println("your number is above fifty");
				} else 
					{
					System.out.println("your number is below fifty");
				}
				
			}
			
		};
      in.display(23, 13);
	}

}
