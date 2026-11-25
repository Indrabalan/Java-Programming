package com.app.streamApi;

import java.util.*;

public class Exercise11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

		Optional<Integer> op = numbers.stream().filter(num -> num > 25).findAny();

		System.out.println(op.orElse(-1));

	}

}
