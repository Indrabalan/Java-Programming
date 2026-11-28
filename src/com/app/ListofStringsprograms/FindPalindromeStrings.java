package com.app.ListofStringsprograms;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindPalindromeStrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> list = Arrays.asList("madam", "java", "level");

		List<String> name = list.stream().filter(n -> new StringBuilder(n).reverse().toString().equalsIgnoreCase(n))
				.toList();

		System.out.println(name);

		// find both palindrome and non-palindrome

		Map<Boolean, List<String>> result = list.stream()
				.collect(Collectors.partitioningBy(s -> new StringBuilder(s).reverse().toString().equalsIgnoreCase(s)));
		
		System.out.println("Palindrome : "+result.get(true));
		System.out.println("Non-Palindrome : "+result.get(false));

	}

}
