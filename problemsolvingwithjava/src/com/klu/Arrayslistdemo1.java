package com.klu;


import java.util.LinkedList;

public class Arrayslistdemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<String> al=new LinkedList<String>();
		al.add("vivek");
		al.add("prem sai ");
		al.add("tina");
		al.add("rakesh");
		System.out.println(al);
		al.remove("tina");
	System.out.println(	al.isEmpty());
		System.out.println(al);

	}

}
