package com.app.streamhigh;

import java.util.*;
import java.util.stream.Collectors;

public class ToMapWithStream {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("Raj", "Kumar", "Priya");

		Map<String, Integer> nameCount = names.stream().collect(Collectors.toMap(n->n, String::length));
		
		System.out.println(nameCount);
	}

}
