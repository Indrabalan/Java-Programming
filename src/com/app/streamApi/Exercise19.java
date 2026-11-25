package com.app.streamApi;

import java.util.*;

public class Exercise19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = Arrays.asList(10, 20, 30, 40);

		Optional<Integer> sum = list.stream().reduce((a, b) -> a + b);

		System.out.println(sum.orElse(0));

	}

}
