package com.app.arrayBased;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class FindUniqueElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] num = { 1, 2, 2, 3, 4, 4 };

		int[] result = Arrays.stream(num).boxed().collect(Collectors.groupingBy(n -> n, Collectors.counting()))
				.entrySet().stream().filter(n -> n.getValue() == 1).mapToInt(Map.Entry::getKey).toArray();

		System.out.println(Arrays.toString(result));

	}

}
