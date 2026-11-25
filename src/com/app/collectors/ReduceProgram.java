package com.app.collectors;

import java.util.Arrays;
import java.util.List;

public class ReduceProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(2, 4, 6, 8, 10);

		int result = numbers.stream().reduce(1, (a, b) -> a * b);

		System.out.println(result);

		List<Integer> numbers1 = Arrays.asList(15, 45, 25, 80, 10, 60);

		int max = numbers1.stream().reduce(Integer.MIN_VALUE, (a, b) -> Math.max(a, b));

		System.out.println(max);

		int min = numbers1.stream().reduce(Integer.MAX_VALUE, (a, b) -> Math.min(a, b));

		System.out.println(min);

	}

}
