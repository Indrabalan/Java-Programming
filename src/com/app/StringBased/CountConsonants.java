package com.app.StringBased;

import java.util.Map;
import java.util.stream.Collectors;

public class CountConsonants {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "hello";

		Long count = name.chars().mapToObj(c -> (char) c).filter(n -> "aeiou".indexOf(n) == -1).count();

		System.out.println(count);

		Map<Character, Long> result = name.chars().mapToObj(c -> (char) c).filter(n -> "aeiou".indexOf(n) == -1)
				.collect(Collectors.groupingBy(n -> n, Collectors.counting()));
		
		
		System.out.println(result);
	}

}
