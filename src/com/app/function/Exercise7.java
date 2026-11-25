package com.app.function;

import java.util.function.Function;

public class Exercise7 {
	
	public static void main(String[] args) {
		
		Function<String,String> trim = str -> str.trim();

		Function<String, String> toUpperCase = str -> str.toUpperCase();
		
		Function<String,String> addPrefix = str -> "TECH-"+str;
		
		Function<String,String> process = trim.andThen(toUpperCase).andThen(addPrefix);
		
		System.out.println(process.apply(" java "));
		System.out.println(process.apply(" spring boot "));

	}

}
