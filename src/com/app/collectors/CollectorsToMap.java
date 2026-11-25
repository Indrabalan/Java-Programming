package com.app.collectors;

import java.sql.ResultSet;
import java.util.*;
import java.util.stream.Collectors;

public class CollectorsToMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> employees1 = Arrays.asList("Indra", "Muthu", "Ravi");

		Map<String, Integer> result = employees1.stream()
				.collect(Collectors.toMap(keyMapper -> keyMapper, valueMapper -> valueMapper.length()));

		System.out.println(result);

		List<String> employees2 = Arrays.asList("Indra", "Muthu", "Ravi", "Kumar", "Arun");

		Map<String, Integer> result1 = employees2.stream()
				.collect(Collectors.toMap(key -> key, value -> value.length()));

		System.out.println(result1);

		List<String> employees3 = Arrays.asList("John", "David", "John", "Smith", "David", "John");

		Map<String, Integer> result3 = employees3.stream()
				.collect(Collectors.toMap(key -> key, value -> value.length(), (oldValue, newValue) -> oldValue));

		System.out.println(result3);
	}

}
