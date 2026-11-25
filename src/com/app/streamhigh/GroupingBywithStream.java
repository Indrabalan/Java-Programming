package com.app.streamhigh;

import java.util.*;
import java.util.stream.Collectors;

public class GroupingBywithStream {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("Raj", "Kumar", "Raj", "Priya", "Kumar", "Raj");

		Map<String, Long> nameCount = names.stream().collect(Collectors.groupingBy(n -> n, Collectors.counting()));

		System.out.println(nameCount);
	}

}
