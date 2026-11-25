package com.app.streamApi;

import java.util.*;

public class Exercise15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(45, 12, 78, 23, 9, 56);

		Optional<Integer> min = numbers.stream().min(Integer::compareTo);

		System.out.println(min.orElse(0));

	}

}
