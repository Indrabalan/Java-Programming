package com.app.test2;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numList = Arrays.asList(10, 20, 10, 30, 20);

		List<Integer> onlyUnique = numList.stream().distinct().toList();

		System.out.println(onlyUnique);

		List<Integer> result = numList.stream()
				.collect(Collectors.groupingBy(n -> n, LinkedHashMap::new, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() == 1).map(Map.Entry::getKey).toList();
		
		
		System.out.println(result);

	}

}
