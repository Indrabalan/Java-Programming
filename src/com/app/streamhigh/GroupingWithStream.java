package com.app.streamhigh;

import java.util.*;
import java.util.stream.Collectors;

public class GroupingWithStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList("Raj", "Kumar", "Priya", "Ram");

		Map<Character, Integer> result = names.stream()
				.collect(Collectors.toMap(n -> Character.toUpperCase(n.charAt(0)), String::length, Integer::sum));

		System.out.println(result);

		// groupingBy

		Map<Character, Integer> res = names.stream().collect(
				Collectors.groupingBy(n -> Character.toUpperCase(n.charAt(0)), Collectors.summingInt(String::length)));

		System.out.println(res);

	}

}
