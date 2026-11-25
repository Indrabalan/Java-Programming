package com.app.streamApi;

import java.util.*;

public class Exercise16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(45, 12, 78, 23, 9, 56);

		Optional<Integer> max = numbers.stream().max(Integer::compareTo);

		System.out.println(max.orElse(0));

	}

}
