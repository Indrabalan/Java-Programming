package com.app.test2;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

public class ParallelStreamTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35, 40, 45, 50);

		numbers.parallelStream().filter(n -> n % 2 == 0).forEachOrdered(n -> System.out.println(n));

		List<Integer> numbers1 = Arrays.asList(10, 20, 30, 40, 50);

		int sum = numbers1.parallelStream().reduce(0, Integer::sum);

		System.out.println(sum);

		List<Integer> numbers2 = Arrays.asList(10, 45, 20, 90, 35, 75);

		IntSummaryStatistics result = numbers2.stream().collect(Collectors.summarizingInt(n -> n));

		System.out.println(result.getAverage());
		System.out.println(result.getCount());
		System.out.println(result.getMax());
		System.out.println(result.getMin());
		System.out.println(result.getSum());

		// max

		int max = numbers2.stream().max(Integer::compareTo).get();

		System.out.println(max);

		int min = numbers2.stream().min(Integer::compareTo).get();

		System.out.println(min);

		// parallel Stream

		int max1 = numbers2.parallelStream().max(Integer::compareTo).get();
		
		System.out.println(max1);
		
		int min1 = numbers2.parallelStream().min(Integer::compareTo).get();
		
		System.out.println(min1);

	}

}
