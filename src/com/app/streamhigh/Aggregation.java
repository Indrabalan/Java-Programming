package com.app.streamhigh;

import java.util.*;

public class Aggregation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(2, 3, 4, 5);

		int total = numbers.stream().reduce(1, (a, b) -> a * b);

		System.out.println(total);

		int totalResult = numbers.stream().reduce(Integer::sum).orElse(0);

		System.out.println(totalResult);
		
		List<Integer> numbers2 = Arrays.asList(1, 2, 3, 4, 5);

		int sum = numbers2.parallelStream().reduce(0, Integer::sum);

		System.out.println(sum);  
	}

}
