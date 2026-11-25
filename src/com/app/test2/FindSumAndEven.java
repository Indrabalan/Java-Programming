package com.app.test2;

import java.util.*;
import java.util.stream.Collectors;

public class FindSumAndEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numList = Arrays.asList(10, 20, 30, 40);

		int sum1 = numList.stream().collect(Collectors.summingInt(Integer::intValue));

		System.out.println(sum1);

		int sum2 = numList.stream().mapToInt(Integer::valueOf).sum();

		System.out.println(sum2);

		IntSummaryStatistics sum3 = numList.stream().collect(Collectors.summarizingInt(n -> n));

		System.out.println(sum3.getSum());

	}

}
