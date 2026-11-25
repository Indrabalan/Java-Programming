package com.app.supplier;

import java.util.function.*;
public class Exercise6 {
	
	public static void main(String[] args) {
		
		Supplier<Double> getRandomNumber = () -> 100+(Math.random()*900);
		
		System.out.println(getRandomNumber.get());
		System.out.println(getRandomNumber.get());
		System.err.println(getRandomNumber.get());
		System.err.println(getRandomNumber.get());
		System.err.println(getRandomNumber.get());
		System.err.println(getRandomNumber.get());
		System.err.println(getRandomNumber.get());
		
	}

}
