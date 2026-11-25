package com.app.streamApi;

import java.util.*;

public class Exercise12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30);

		boolean result = numbers.stream().anyMatch(num -> num > 25);

		System.out.println(result);

	}

}
