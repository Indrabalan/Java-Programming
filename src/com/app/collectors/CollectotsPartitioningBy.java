package com.app.collectors;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class CollectotsPartitioningBy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> marks = Arrays.asList(35, 45, 60, 25, 80, 90, 30, 75, 50);

		Map<Boolean, List<Integer>> result = marks.stream().collect(Collectors.partitioningBy(n -> n >= 50));

		System.out.println(result);

		List<Integer> numbers = Arrays.asList(15, 25, 35, 45, 55);

		int result1 = numbers.stream().mapToInt(n -> n).sum();

		System.out.println(result1);

		List<Integer> numbers1 = Arrays.asList(10, 20, 30, 40, 50);

		double result2 = numbers1.stream().mapToInt(n -> n).average().orElse(0.0);

		System.out.println(result2);

		List<Integer> numbers2 = Arrays.asList(45, 12, 78, 5, 90, 23);

		int max = numbers2.stream().mapToInt(n -> n).max().orElse(0);
		int min = numbers2.stream().mapToInt(n -> n).min().orElse(0);

		System.out.println("Max : " + max);
		System.out.println("Min : " + min);

		List<Integer> numbers3 = Arrays.asList(10, 20, 30, 40, 50);

		IntSummaryStatistics result3 = numbers3.stream().collect(Collectors.summarizingInt(n -> n));

		System.out.println(result3);

		IntSummaryStatistics result4 = numbers3.stream().mapToInt(n -> n).summaryStatistics();

		System.out.println(result4);

	}

}
