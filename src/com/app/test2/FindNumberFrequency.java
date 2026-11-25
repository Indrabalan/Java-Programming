package com.app.test2;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindNumberFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numList = Arrays.asList(10, 20, 10, 30);

		numList.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting())).entrySet().stream()
				.forEach(n -> {
					System.out.println(n.getKey() + " : " + n.getValue());
				});

		Map<Integer, Long> num = numList.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting()));

		System.out.println(num);

	}

}
