package com.app.function;


import java.util.function.*;
public class Exercise2 {
	
	public static void main(String[] args) {
		
		Function<String,Integer> getStringLength = str -> str.length();
		
		System.out.println(getStringLength.apply("Java"));
		System.out.println(getStringLength.apply("Spring Boot"));
		System.out.println(getStringLength.apply("Microservices"));
	}

}
