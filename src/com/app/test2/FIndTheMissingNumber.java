package com.app.test2;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FIndTheMissingNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 5, 3, 6, 2, 1 };

		int missingNum = IntStream.rangeClosed(1, arr.length + 1).sum() - Arrays.stream(arr).sum();

		System.out.println(missingNum);

		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

		Map<Boolean, List<Integer>> result = numbers.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));

		System.out.println(result.get(true));
		System.out.println(result.get(false));

		List<String> list = Arrays.asList("madam", "java", "level", "spring", "radar", "hello", "mom");

		Map<Boolean, List<String>> result1 = list.stream().collect(Collectors.partitioningBy(
				n -> IntStream.range(0, n.length() / 2).allMatch(i -> n.charAt(i) == n.charAt(n.length() - 1 - i))));

		System.out.println("Palindrome: " + result1.get(true));
		System.out.println("Non-Palindrome: " + result1.get(false));

	}

}
