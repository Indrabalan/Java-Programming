package com.app.StringBased;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class FindWordFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String text = "java is fun and java is powerful";
		
		Map<String, Long> result = Arrays.stream(text.toLowerCase().split("\\s"))
				.collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

		System.out.println(result);

	}

}
