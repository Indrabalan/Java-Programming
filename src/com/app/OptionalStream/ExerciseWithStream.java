package com.app.OptionalStream;

import java.util.*;

public class ExerciseWithStream {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("Raj", "Kumar", "Anand", "Ravi");

		String name = names.stream().filter(n -> n.startsWith("A")).findFirst().map(String::toUpperCase).orElse("Not Found");

		System.out.println(name);
	}
}
