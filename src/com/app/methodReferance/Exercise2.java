package com.app.methodReferance;

import java.util.function.*;
public class Exercise2 {

	public static int square(int num) {

		return num * num;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Function<Integer,Integer> squareFunction = Exercise2::square;
		
		System.out.println(squareFunction.apply(5));
		System.out.println(squareFunction.apply(10));
		System.out.println(squareFunction.apply(-4));
		

	}

}
