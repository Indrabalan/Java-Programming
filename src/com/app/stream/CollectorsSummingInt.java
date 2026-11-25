package com.app.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectorsSummingInt {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

		Integer result = numbers.stream().collect(Collectors.summingInt(n -> n));

		System.out.println(result);
	}

}
