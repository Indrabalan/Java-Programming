package com.app.test2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FindTopThreeDistinctNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Find top three distinct numbers

		List<Integer> numbers = Arrays.asList(10, 50, 90, 30, 80);
		
		
		List<Integer> result = numbers.stream().distinct().sorted(Comparator.reverseOrder()).limit(3).toList();
		
		
		System.out.println(result);

	}

}
