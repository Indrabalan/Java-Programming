package com.app.streamhigh;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingwithListStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList("raj", "ravi", "kumar", "kiran", "priya", "ram");

		// {p=[PRIYA], r=[RAJ, RAVI, RAM], k=[KUMAR, KIRAN]}

		Map<Character, List<String>> list = names.stream()
				.collect(Collectors.groupingBy(n -> n.charAt(0), Collectors.mapping(String::toUpperCase, Collectors.toList())));

		System.out.println(list);

	}

}
