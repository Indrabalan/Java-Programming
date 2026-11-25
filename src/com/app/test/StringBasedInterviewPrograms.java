package com.app.test;

import java.util.LinkedHashMap;
import java.util.*;
import java.util.stream.Collectors;

public class StringBasedInterviewPrograms {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Find the first non-repeated character in a string.

		String name = "Indrabalan";

		name.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(n -> n, LinkedHashMap::new, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() == 1).map(Map.Entry::getKey).findFirst().ifPresent(System.out::println);

		// Find the first repeated character in a string.

		name.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(n -> n, LinkedHashMap::new, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).map(Map.Entry::getKey).findFirst().ifPresent(System.out::println);

		// Find all non-repeated characters.

		List<Character> re = name.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(n -> n, LinkedHashMap::new, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());

		System.out.println(re);

		// Find duplicate words in a sentence.

		String sentence = "java is great and java is fun";

		Arrays.stream(sentence.split("\\s+"))
				.collect(Collectors.groupingBy(n -> n, LinkedHashMap::new, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).forEach(n -> {
					System.out.println(n.getKey() + " = " + n.getValue());
				});
		
		Arrays.stream(sentence.split("\\s+"))
		.collect(Collectors.groupingBy(n -> n, LinkedHashMap::new, Collectors.counting())).entrySet().stream()
		.filter(n -> n.getValue() == 1).forEach(n -> {
			System.out.println(n.getKey() + " = " + n.getValue());
		});

		Arrays.stream(sentence.split("\\s+"))
		      .collect(Collectors.groupingBy(w -> w, LinkedHashMap::new, Collectors.counting()))
		      .entrySet().stream()
		      .filter(e -> e.getValue() == 1)
		      .map(Map.Entry::getKey)
		      .findFirst()
		      .ifPresent(System.out::println);

	}

}
