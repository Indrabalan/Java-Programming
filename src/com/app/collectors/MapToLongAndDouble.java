package com.app.collectors;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapToLongAndDouble {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

		long total = numbers.stream().mapToLong(Integer::longValue).sum();

		System.out.println(total);

		Double total1 = numbers.stream().mapToDouble(Integer::doubleValue).average().orElse(0);

		System.out.println(total1);

	}

}
