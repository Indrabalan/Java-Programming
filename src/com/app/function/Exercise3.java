package com.app.function;

import java.util.function.*;
public class Exercise3 {
	
	public static void main(String[] args) {
		
		Function<Integer,Integer> squre = num -> num * num;
		
		System.out.println(squre.apply(5));
		System.out.println(squre.apply(10));
		System.out.println(squre.apply(-4));
	}

}
