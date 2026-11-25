package com.app.test;

import java.util.*;

public class SummaryStatistics {

	public static void main(String args[]) {

		List<Integer> numbers = Arrays.asList(10, 20, 5, 40, 25);

		// sum, max , min , average and count

		IntSummaryStatistics stats = numbers.stream().mapToInt(Integer::intValue).summaryStatistics();

		System.out.println("Sum :" + stats.getSum());
		System.out.println("Min :" + stats.getMin());
		System.out.println("Max :" + stats.getMax());
		System.out.println("Average :" + stats.getAverage());
		System.out.println("Count :" + stats.getCount());

	}

}
