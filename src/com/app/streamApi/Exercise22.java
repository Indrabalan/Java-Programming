package com.app.streamApi;

import java.util.*;

public class Exercise22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> sentences = Arrays.asList("Java is powerful", "Stream API is useful", "Spring Boot is popular");

		sentences.stream().flatMap(str -> Arrays.stream(str.split(" "))).forEach(System.out::println);

	}

}
