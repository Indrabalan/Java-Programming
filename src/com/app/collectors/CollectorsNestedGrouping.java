package com.app.collectors;

import java.util.*;
import java.util.stream.Collectors;

public class CollectorsNestedGrouping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> employees = Arrays.asList("Indra", "Muthu", "Ravi", "Kumar", "Arun", "Manoj", "John", "David");

		Map<Integer, Map<Character, List<String>>> result = employees.stream()
				.collect(Collectors.groupingBy(n -> n.length(), Collectors.groupingBy(n -> n.charAt(0))));

		System.out.println(result);

	}

}
