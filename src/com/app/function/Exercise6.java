package com.app.function;

import java.util.function.*;

public class Exercise6 {

	public static void main(String[] args) {
		
		Function<String,String> trim = str -> str.trim();

		Function<String, String> toUpperCase = str -> str.toUpperCase();

		Function<String, Integer> getLength = str -> str.length();

		Function<String, Integer> process = trim.andThen(toUpperCase).andThen(getLength);

		System.out.println(process.apply(" java spring "));
	}

}
