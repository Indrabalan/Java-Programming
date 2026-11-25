package com.app.streamhigh;

import java.util.*;
import java.util.stream.Collectors;

public class MaxByWithStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList("Raj", "Kumar", "Priya");

		Optional<String> names1 = names.stream().collect(Collectors.maxBy(Comparator.comparingInt(String::length)));

		System.out.println(names1);

		Optional<String> names2 = names.stream().collect(Collectors.minBy(Comparator.comparingInt(String::length)));
		
		System.out.println(names2);

	}

}
