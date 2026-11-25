package com.app.collectors;

import java.util.*;

import java.util.stream.*;

public class CollectionGrouping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList("Indra", "Muthu", "Ravi", "Kumar", "Arun");

		Map<Integer, List<String>> result1 = names.stream().collect(Collectors.groupingBy(n -> n.length()));

		System.out.println(result1);

		List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35, 40, 45, 50);

		Map<String, List<Integer>> result2 = numbers.stream()
				.collect(Collectors.groupingBy(n -> n % 2 == 0 ? "Even" : "Odd"));

		System.out.println(result2);

		List<String> employees = Arrays.asList("Indra", "Muthu", "Ravi", "Kumar", "Arun", "Manoj", "John", "David");
		
		Map<Integer,Long> result =   employees.stream().collect(Collectors.groupingBy(n->n.length(),Collectors.counting()));
		
		System.out.println(result);
	}

}
