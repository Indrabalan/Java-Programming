package com.app.streamhigh;

import java.util.stream.*;

import java.util.*;

public class PartitioningBywithStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35);

		Map<Boolean, List<Integer>> list = numbers.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));

		System.out.println(list);

	}

}
