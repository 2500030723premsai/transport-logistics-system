package com.klu;
@FunctionalInterface
interface A{
	void show(int i);
}
public class LamdaDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        A obj=(i)->
        System.out.println("the value of A is"+i);
	}

}
