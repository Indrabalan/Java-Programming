package com.app.StringBased;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindDuplicateCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String text = "Programming";

		Map<Character, Long> duplicate = text.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

		System.out.println(duplicate);

		List<Character> list = text.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());

		System.out.println(list);

		text.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet()
				.stream().filter(n -> n.getValue() > 1).forEach(e -> {
					System.out.println(e.getKey() + " : " + e.getValue());
				});

	}

}
