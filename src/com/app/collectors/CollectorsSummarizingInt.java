package com.app.collectors;

import java.util.*;
import java.util.stream.*;

public class CollectorsSummarizingInt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> salaries = Arrays.asList(20000, 25000, 30000, 35000, 40000, 45000, 50000);

		IntSummaryStatistics result = salaries.stream().filter(n -> n > 25000)
				.collect(Collectors.summarizingInt(n -> n));

		System.out.println("Average :" + result.getAverage());
		System.out.println("Count :" + result.getCount());
		System.out.println("Sum :" + result.getSum());
		System.out.println("Max :" + result.getMax());
		System.out.println("Min :" + result.getMin());

	}

}
