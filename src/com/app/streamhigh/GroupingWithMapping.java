package com.app.streamhigh;

import java.util.*;
import java.util.stream.Collectors;

public class GroupingWithMapping {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("raj", "ravi", "kumar", "kiran", "priya");

		Map<Character, List<String>> mapListNames = names.stream()
				.collect(Collectors.groupingBy(n -> n.charAt(0), Collectors.mapping(String::toUpperCase,Collectors.toList())));

		System.out.println(mapListNames);

	}

}
