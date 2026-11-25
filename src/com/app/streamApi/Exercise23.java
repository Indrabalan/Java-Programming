package com.app.streamApi;

import java.util.Arrays;
import java.util.List;

public class Exercise23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> sentences = Arrays.asList("Java is powerful", "Stream API is useful", "Spring Boot is popular");

		//sentences.stream().map(str -> str).forEach(System.out::println);

		sentences.stream().flatMap(str -> Arrays.stream(str.split(" "))).forEach(System.out::println);

	}

}
