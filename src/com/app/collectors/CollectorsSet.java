package com.app.collectors;

import java.util.*;
import java.util.stream.*;

public class CollectorsSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(10, 20, 10, 30, 20, 40);

		Set<Integer> result1 = numbers.stream().collect(Collectors.toSet());

		System.out.println(result1);

		Set<Integer> result2 = numbers.stream().collect(Collectors.toCollection(TreeSet::new));

		System.out.println(result2);

		List<String> departments = Arrays.asList("IT", "HR", "Finance", "IT", "HR", "Operations");

		Set<String> uniqueDepartments = departments.stream().collect(Collectors.toSet());

		System.out.println(uniqueDepartments);

	}

}
