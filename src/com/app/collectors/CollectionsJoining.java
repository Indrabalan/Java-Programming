package com.app.collectors;

import java.util.*;
import java.util.stream.Collectors;

public class CollectionsJoining {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList("Java", "Spring", "Hibernate");

		String result = names.stream().collect(Collectors.joining(", "));

		System.out.println(result);

		List<String> employees = Arrays.asList("Indra", "Muthu", "Ravi", "Kumar", "Arun");

		String result1 = employees.stream().filter(n -> n.length() > 4).collect(Collectors.joining(", ", "[", "]"));

		System.out.println(result1);

	}

}
