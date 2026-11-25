package com.app.test2;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindEvenAndOddNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6);

		Map<String, List<Integer>> grouped = list.stream()
				.collect(Collectors.groupingBy(n -> n % 2 == 0 ? "Even" : "Odd"));

		System.out.println(grouped);

		Map<Boolean, List<Integer>> list1 = list.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));

		System.out.println(list1.get(true));
		System.out.println(list1.get(false));

	}

}
