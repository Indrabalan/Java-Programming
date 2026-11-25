package com.app.streamApi;

import java.util.*;

public class Exercise14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

		boolean result = numbers.stream().noneMatch(n -> n > 100);

		System.out.println(result);

	}

}
