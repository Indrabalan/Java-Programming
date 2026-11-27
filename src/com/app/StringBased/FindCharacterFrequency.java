package com.app.StringBased;

import java.util.Map;
import java.util.stream.Collectors;

public class FindCharacterFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "Java";

		name.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet()
				.stream().forEach(n -> {
					System.out.println(n.getKey() + " : " + n.getValue());
				});

		Map<Character, Long> result = name.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

		System.out.println(result);

	}

}