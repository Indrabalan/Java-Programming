package com.app.collectors;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectorsAveragingInt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> salaries = Arrays.asList(20000, 25000, 30000, 35000, 40000, 45000);

		Double result = salaries.stream().filter(n -> n > 25000).collect(Collectors.averagingInt(n -> n));

		System.out.println(result);

	}

}
