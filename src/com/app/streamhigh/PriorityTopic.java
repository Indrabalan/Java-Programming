package com.app.streamhigh;

import java.util.*;
import java.util.stream.Collectors;

public class PriorityTopic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(5, 2, 8, 2, 1, 5, 9);

		List<Integer> result = numbers.stream().distinct().sorted().skip(2).limit(3).collect(Collectors.toList());

		System.out.println(result);// [5, 8, 9]

		
		List<Integer> numbersa = Arrays.asList(1, 2, 3, 4, 5);

		numbersa.parallelStream().forEach(System.out::println);

		numbersa.parallelStream().forEachOrdered(System.out::println);
		
		
		List<Integer> numbers2 = Arrays.asList(1, 2, 3, 4, 5);

		long count = numbers2.stream()
		    .peek(n -> System.out.println("Peek: " + n))
		    .count();

		System.out.println("Count: " + count);
	}

}
