package com.app.stream;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

public class CollectorsSummarizingInt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

		// count ,sum, min, max and Average

		IntSummaryStatistics stats = numbers.stream().collect(Collectors.summarizingInt(n -> n));

		System.out.println("count: " + stats.getCount());
		System.out.println("sum: " + stats.getSum());
		System.out.println("Minimum: " + stats.getMin());
		System.out.println("Maximum: " + stats.getMax());
		System.out.println("Average: " + stats.getAverage());
	}

}
