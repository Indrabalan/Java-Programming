package com.app.supplier;


import java.util.function.*;
public class Exercise2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Supplier<Integer> randomNumber = () -> (int) (Math.random()*100)+1;
		
		System.out.println(randomNumber.get());
		System.out.println(randomNumber.get());
		System.out.println(randomNumber.get());

	}

}
