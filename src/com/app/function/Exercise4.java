package com.app.function;

import java.util.function.*;

public class Exercise4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Function<String, Integer> getWordCount = str -> {

			String[] word = str.split(" ");

			return word.length;

		};

		System.out.println(getWordCount.apply("java is powerful"));
		System.out.println(getWordCount.apply("spring boot is great"));
		System.out.println(getWordCount.apply("Microservice Architecture"));

	}

}
