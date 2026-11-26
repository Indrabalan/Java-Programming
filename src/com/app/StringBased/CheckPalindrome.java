package com.app.StringBased;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CheckPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "madam";

		boolean isPalindrome = new StringBuilder(str).reverse().toString().equalsIgnoreCase(str);

		System.out.println(isPalindrome);

		List<String> list = Arrays.asList("madam", "hello", "level", "java", "racecar");

		List<String> list1 = list.stream().filter(s -> new StringBuilder(s).reverse().toString().equalsIgnoreCase(s))
				.toList();

		System.out.println(list1);

		Map<Boolean, List<String>> list2 = list.stream()
				.collect(Collectors.partitioningBy(n -> new StringBuilder(n).reverse().toString().equalsIgnoreCase(n)));

		System.out.println(list2.get(true));

		System.out.println(list2.get(false));

	}

}
