package com.app.streamhigh;

import java.util.*;

public class StreamShortCircuitOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(2, 4, 6, 8, 9);

		boolean anyOdd = numbers.stream().anyMatch(n -> n % 2 != 0);

		boolean allEven = numbers.stream().allMatch(n -> n % 2 == 0);

		boolean nonNum = numbers.stream().noneMatch(n -> n < 0);

		System.out.println("Any Odd : " + anyOdd);
		System.out.println("Any even :" + allEven);
		System.out.println("No negative :" + nonNum);
		
		
		List<Integer> numbers1 = Arrays.asList(1, 2, 3, 4, 5);

		numbers1.stream()
		       .filter(n -> {
		           System.out.println("Filter: " + n);
		           return n > 2;
		       })
		       .map(n -> {
		           System.out.println("Map: " + n);
		           return n * 2;
		       })
		       .findFirst();
	}

}
