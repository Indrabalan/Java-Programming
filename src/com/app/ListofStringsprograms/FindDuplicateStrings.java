package com.app.ListofStringsprograms;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindDuplicateStrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> list = Arrays.asList("Java", "Spring Boot", "java");

		list.stream().map(String::toLowerCase).collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).map(Map.Entry::getKey).forEach(n -> {
					System.out.println(n);
				});

		List<String> dup = list.stream().map(String::toLowerCase).collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet()
				.stream().filter(n -> n.getValue() > 1).map(Map.Entry::getKey).toList();
		
		
		
		System.out.println(dup);
		
		
	   List<String> result =  list.stream().map(String::toLowerCase).distinct().toList();
	   
	   System.out.println(result);
	}

}
