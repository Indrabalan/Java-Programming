package com.app.streamhigh;

import java.util.*;
import java.util.stream.Collectors;

public class SummarizingIntWithStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

		IntSummaryStatistics result = numbers.stream().collect(Collectors.summarizingInt(n -> n));

		System.out.println(result.getCount());
		System.out.println(result.getSum());
		System.out.println(result.getMin());
		System.out.println(result.getMax());
		System.out.println(result.getAverage());

	}

}
