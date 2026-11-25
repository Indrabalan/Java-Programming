package com.app.streamhigh;

import java.util.*;
import java.util.stream.*;

public class GroupingCountingwithmappingStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList("raj", "ravi", "kumar", "kiran", "priya", "ram");

		// {r=3, k=2, p=1}

		Map<Character, Long> result = names.stream()
				.collect(Collectors.groupingBy(n -> n.charAt(0), Collectors.counting()));

		System.out.println(result);
	}

}
