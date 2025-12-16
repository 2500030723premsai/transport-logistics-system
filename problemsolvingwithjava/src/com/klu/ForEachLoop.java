package com.klu;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class ForEachLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> nums=Arrays.asList(4,5,16,17,8,39);
		Stream<Integer> s1=nums.stream();
		Stream<Integer> s2=s1.filter(n->n%2==0);
		Stream<Integer> s3=s2.map(n->n*2);
		int result=s3.reduce(0,(a,b)->(a+b));
		System.out.println(result);
		
		//s3.forEach((t)->System.out.println(t));
		
	}
	

}
