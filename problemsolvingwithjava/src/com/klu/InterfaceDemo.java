package com.klu;
interface D {
	void display();
	
}
public class InterfaceDemo {

	public static void main(String[] args) {
	 D obj=new D(){

		@Override
		public void display() {
			// TODO Auto-generated method stub
			System.out.println("absd");
			
		}
		 
	 };
	 obj.display();

	}

}
