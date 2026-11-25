package com.app.test2;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numList = Arrays.asList(10, 20, 10, 30, 20);

//		Map<Integer,Long> conts = numList.stream().collect(Collectors.groupingBy(n->n,Collectors.counting()))
//		                                    .entrySet().stream().filter(n->n.getValue()>1).map(Map.Entry::getKey);

		numList.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.filter(n -> n.getValue() > 1).forEach(n -> {
					System.out.println(n.getKey() + " : " + n.getValue());
				});

		Map<Integer, Long> count = numList.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting()))
				.entrySet().stream().filter(n -> n.getValue() > 1)
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

		System.out.println(count);
	}

}
