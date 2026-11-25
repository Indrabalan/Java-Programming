package com.app.streamhigh;

import java.util.*;
import java.util.stream.Collectors;

public class PartitioningByStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35);

		Map<Boolean, Long> count = numbers.stream()
				.collect(Collectors.partitioningBy(n -> n % 2 != 0, Collectors.counting()));

		System.out.println(count);

	}

}
