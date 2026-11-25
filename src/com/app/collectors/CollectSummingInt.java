package com.app.collectors;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectSummingInt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80);

		Integer result = numbers.stream().filter(n -> n > 30).collect(Collectors.summingInt(n -> n));

		System.out.println(result);

	}

}
