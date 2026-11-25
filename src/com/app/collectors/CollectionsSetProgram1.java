package com.app.collectors;

import java.util.Arrays;
import java.util.*;
import java.util.stream.Collectors;

public class CollectionsSetProgram1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(5, 10, 15, 10, 20, 25, 15, 30, 5, 35);

//		Set<Integer> result1 = numbers.stream().filter(n -> n > 10).collect(Collectors.toCollection(TreeSet::new));
		Set<Integer> result1 = numbers.stream().filter(n -> n > 10).collect(Collectors.toSet());

		System.out.println(result1);
		System.out.println("Unique count = " + result1.size());
	}

}
