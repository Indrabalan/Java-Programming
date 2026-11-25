package com.app.stream;

import java.util.*;
import java.util.stream.Collectors;

public class CollectorsToSet1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(10, 20, 10, 30, 20, 40, 30, 50);
		
		Set<Integer>result1 =numbers.stream().collect(Collectors.toSet());
		List<Integer>result2 =numbers.stream().collect(Collectors.toList());
		
		System.out.println(result1);
		System.out.println(result2);

	}

}
