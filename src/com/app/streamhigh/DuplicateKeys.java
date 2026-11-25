package com.app.streamhigh;

import java.util.*;
import java.util.stream.Collectors;

public class DuplicateKeys {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList("Raj", "Kumar", "Raj");
		Map<String, Integer> result = names.stream()
				.collect(Collectors.toMap(n -> n, String::length,(a,b)->a));

		System.out.println(result);

	}

}
